package defpackage;

import android.app.DownloadManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.a;
public final class ir0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public hr0 f;

    public ir0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    hr0 hr0Var = new hr0(this, new JSONObject(str));
                    File file = hr0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(hr0Var);
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public static void a() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("botdownloads_" + i, 0).edit().clear().apply();
        }
        g.clear();
    }

    public static ir0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        ir0 ir0Var = (ir0) hashMap.get(pair);
        if (ir0Var == null) {
            ir0 ir0Var2 = new ir0(context, i, j);
            hashMap.put(pair, ir0Var2);
            return ir0Var2;
        }
        return ir0Var;
    }

    public final void b(String str, String str2) {
        hr0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        hr0 hr0Var = new hr0(this, str, str2);
        this.f = hr0Var;
        hr0Var.l = false;
        this.e.add(hr0Var);
        f();
        e();
    }

    public final hr0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hr0 hr0Var = (hr0) obj;
            if (TextUtils.equals(hr0Var.b, str) && hr0Var.h) {
                return hr0Var;
            }
        }
        return null;
    }

    public final void e() {
        yv7.f(this.b).k(yv7.Q3, new Object[0]);
    }

    public final void f() {
        String absolutePath;
        int i = 0;
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botdownloads_" + this.b, 0).edit();
        edit.clear();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hr0 hr0Var = (hr0) obj;
            hr0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", hr0Var.b);
                jSONObject.put("file_name", hr0Var.c);
                jSONObject.put("size", hr0Var.g);
                File file = hr0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", hr0Var.h);
                jSONObject.put("mime", hr0Var.e);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

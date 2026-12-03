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
public final class kq0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public jq0 f;

    public kq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    jq0 jq0Var = new jq0(this, new JSONObject(str));
                    File file = jq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(jq0Var);
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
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

    public static kq0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        kq0 kq0Var = (kq0) hashMap.get(pair);
        if (kq0Var == null) {
            kq0 kq0Var2 = new kq0(context, i, j);
            hashMap.put(pair, kq0Var2);
            return kq0Var2;
        }
        return kq0Var;
    }

    public final void b(String str, String str2) {
        jq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        jq0 jq0Var = new jq0(this, str, str2);
        this.f = jq0Var;
        jq0Var.l = false;
        this.e.add(jq0Var);
        f();
        e();
    }

    public final jq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jq0 jq0Var = (jq0) obj;
            if (TextUtils.equals(jq0Var.b, str) && jq0Var.h) {
                return jq0Var;
            }
        }
        return null;
    }

    public final void e() {
        es7.f(this.b).k(es7.L3, new Object[0]);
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
            jq0 jq0Var = (jq0) obj;
            jq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", jq0Var.b);
                jSONObject.put("file_name", jq0Var.c);
                jSONObject.put("size", jq0Var.g);
                File file = jq0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", jq0Var.h);
                jSONObject.put("mime", jq0Var.e);
            } catch (Exception e) {
                ve4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

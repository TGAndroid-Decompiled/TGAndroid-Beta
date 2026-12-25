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
public final class ks0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public js0 f;

    public ks0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    js0 js0Var = new js0(this, new JSONObject(str));
                    File file = js0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(js0Var);
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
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

    public static ks0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        ks0 ks0Var = (ks0) hashMap.get(pair);
        if (ks0Var == null) {
            ks0 ks0Var2 = new ks0(context, i, j);
            hashMap.put(pair, ks0Var2);
            return ks0Var2;
        }
        return ks0Var;
    }

    public final void b(String str, String str2) {
        js0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        js0 js0Var = new js0(this, str, str2);
        this.f = js0Var;
        js0Var.l = false;
        this.e.add(js0Var);
        f();
        e();
    }

    public final js0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            js0 js0Var = (js0) obj;
            if (TextUtils.equals(js0Var.b, str) && js0Var.h) {
                return js0Var;
            }
        }
        return null;
    }

    public final void e() {
        v28.f(this.b).k(v28.Q3, new Object[0]);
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
            js0 js0Var = (js0) obj;
            js0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", js0Var.b);
                jSONObject.put("file_name", js0Var.c);
                jSONObject.put("size", js0Var.g);
                File file = js0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", js0Var.h);
                jSONObject.put("mime", js0Var.e);
            } catch (Exception e) {
                rk4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

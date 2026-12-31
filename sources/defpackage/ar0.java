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
public final class ar0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public zq0 f;

    public ar0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    zq0 zq0Var = new zq0(this, new JSONObject(str));
                    File file = zq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(zq0Var);
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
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

    public static ar0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        ar0 ar0Var = (ar0) hashMap.get(pair);
        if (ar0Var == null) {
            ar0 ar0Var2 = new ar0(context, i, j);
            hashMap.put(pair, ar0Var2);
            return ar0Var2;
        }
        return ar0Var;
    }

    public final void b(String str, String str2) {
        zq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        zq0 zq0Var = new zq0(this, str, str2);
        this.f = zq0Var;
        zq0Var.l = false;
        this.e.add(zq0Var);
        f();
        e();
    }

    public final zq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zq0 zq0Var = (zq0) obj;
            if (TextUtils.equals(zq0Var.b, str) && zq0Var.h) {
                return zq0Var;
            }
        }
        return null;
    }

    public final void e() {
        ws7.f(this.b).k(ws7.Q3, new Object[0]);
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
            zq0 zq0Var = (zq0) obj;
            zq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", zq0Var.b);
                jSONObject.put("file_name", zq0Var.c);
                jSONObject.put("size", zq0Var.g);
                File file = zq0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", zq0Var.h);
                jSONObject.put("mime", zq0Var.e);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

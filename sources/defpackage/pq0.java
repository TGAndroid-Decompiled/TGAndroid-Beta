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
public final class pq0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public oq0 f;

    public pq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    oq0 oq0Var = new oq0(this, new JSONObject(str));
                    File file = oq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(oq0Var);
                    }
                } catch (Exception e) {
                    if4.g(e, true);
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

    public static pq0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        pq0 pq0Var = (pq0) hashMap.get(pair);
        if (pq0Var == null) {
            pq0 pq0Var2 = new pq0(context, i, j);
            hashMap.put(pair, pq0Var2);
            return pq0Var2;
        }
        return pq0Var;
    }

    public final void b(String str, String str2) {
        oq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        oq0 oq0Var = new oq0(this, str, str2);
        this.f = oq0Var;
        oq0Var.l = false;
        this.e.add(oq0Var);
        f();
        e();
    }

    public final oq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oq0 oq0Var = (oq0) obj;
            if (TextUtils.equals(oq0Var.b, str) && oq0Var.h) {
                return oq0Var;
            }
        }
        return null;
    }

    public final void e() {
        yt7.f(this.b).k(yt7.N3, new Object[0]);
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
            oq0 oq0Var = (oq0) obj;
            oq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", oq0Var.b);
                jSONObject.put("file_name", oq0Var.c);
                jSONObject.put("size", oq0Var.g);
                File file = oq0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", oq0Var.h);
                jSONObject.put("mime", oq0Var.e);
            } catch (Exception e) {
                if4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

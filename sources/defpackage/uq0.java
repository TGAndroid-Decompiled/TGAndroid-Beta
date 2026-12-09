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
public final class uq0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public tq0 f;

    public uq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    tq0 tq0Var = new tq0(this, new JSONObject(str));
                    File file = tq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(tq0Var);
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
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

    public static uq0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        uq0 uq0Var = (uq0) hashMap.get(pair);
        if (uq0Var == null) {
            uq0 uq0Var2 = new uq0(context, i, j);
            hashMap.put(pair, uq0Var2);
            return uq0Var2;
        }
        return uq0Var;
    }

    public final void b(String str, String str2) {
        tq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        tq0 tq0Var = new tq0(this, str, str2);
        this.f = tq0Var;
        tq0Var.l = false;
        this.e.add(tq0Var);
        f();
        e();
    }

    public final tq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tq0 tq0Var = (tq0) obj;
            if (TextUtils.equals(tq0Var.b, str) && tq0Var.h) {
                return tq0Var;
            }
        }
        return null;
    }

    public final void e() {
        dv7.f(this.b).k(dv7.N3, new Object[0]);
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
            tq0 tq0Var = (tq0) obj;
            tq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", tq0Var.b);
                jSONObject.put("file_name", tq0Var.c);
                jSONObject.put("size", tq0Var.g);
                File file = tq0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", tq0Var.h);
                jSONObject.put("mime", tq0Var.e);
            } catch (Exception e) {
                mf4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

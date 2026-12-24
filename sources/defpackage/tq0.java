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
public final class tq0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public sq0 f;

    public tq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    sq0 sq0Var = new sq0(this, new JSONObject(str));
                    File file = sq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(sq0Var);
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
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

    public static tq0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        tq0 tq0Var = (tq0) hashMap.get(pair);
        if (tq0Var == null) {
            tq0 tq0Var2 = new tq0(context, i, j);
            hashMap.put(pair, tq0Var2);
            return tq0Var2;
        }
        return tq0Var;
    }

    public final void b(String str, String str2) {
        sq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        sq0 sq0Var = new sq0(this, str, str2);
        this.f = sq0Var;
        sq0Var.l = false;
        this.e.add(sq0Var);
        f();
        e();
    }

    public final sq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sq0 sq0Var = (sq0) obj;
            if (TextUtils.equals(sq0Var.b, str) && sq0Var.h) {
                return sq0Var;
            }
        }
        return null;
    }

    public final void e() {
        xw7.f(this.b).k(xw7.Q3, new Object[0]);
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
            sq0 sq0Var = (sq0) obj;
            sq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", sq0Var.b);
                jSONObject.put("file_name", sq0Var.c);
                jSONObject.put("size", sq0Var.g);
                File file = sq0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", sq0Var.h);
                jSONObject.put("mime", sq0Var.e);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

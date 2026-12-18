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
public final class lr0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public kr0 f;

    public lr0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    kr0 kr0Var = new kr0(this, new JSONObject(str));
                    File file = kr0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(kr0Var);
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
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

    public static lr0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        lr0 lr0Var = (lr0) hashMap.get(pair);
        if (lr0Var == null) {
            lr0 lr0Var2 = new lr0(context, i, j);
            hashMap.put(pair, lr0Var2);
            return lr0Var2;
        }
        return lr0Var;
    }

    public final void b(String str, String str2) {
        kr0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        kr0 kr0Var = new kr0(this, str, str2);
        this.f = kr0Var;
        kr0Var.l = false;
        this.e.add(kr0Var);
        f();
        e();
    }

    public final kr0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kr0 kr0Var = (kr0) obj;
            if (TextUtils.equals(kr0Var.b, str) && kr0Var.h) {
                return kr0Var;
            }
        }
        return null;
    }

    public final void e() {
        v18.f(this.b).k(v18.N3, new Object[0]);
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
            kr0 kr0Var = (kr0) obj;
            kr0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", kr0Var.b);
                jSONObject.put("file_name", kr0Var.c);
                jSONObject.put("size", kr0Var.g);
                File file = kr0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", kr0Var.h);
                jSONObject.put("mime", kr0Var.e);
            } catch (Exception e) {
                pj4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

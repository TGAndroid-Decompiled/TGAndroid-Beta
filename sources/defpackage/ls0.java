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
public final class ls0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public ks0 f;

    public ls0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    ks0 ks0Var = new ks0(this, new JSONObject(str));
                    File file = ks0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(ks0Var);
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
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

    public static ls0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        ls0 ls0Var = (ls0) hashMap.get(pair);
        if (ls0Var == null) {
            ls0 ls0Var2 = new ls0(context, i, j);
            hashMap.put(pair, ls0Var2);
            return ls0Var2;
        }
        return ls0Var;
    }

    public final void b(String str, String str2) {
        ks0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        ks0 ks0Var = new ks0(this, str, str2);
        this.f = ks0Var;
        ks0Var.l = false;
        this.e.add(ks0Var);
        f();
        e();
    }

    public final ks0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ks0 ks0Var = (ks0) obj;
            if (TextUtils.equals(ks0Var.b, str) && ks0Var.h) {
                return ks0Var;
            }
        }
        return null;
    }

    public final void e() {
        j38.f(this.b).k(j38.Q3, new Object[0]);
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
            ks0 ks0Var = (ks0) obj;
            ks0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", ks0Var.b);
                jSONObject.put("file_name", ks0Var.c);
                jSONObject.put("size", ks0Var.g);
                File file = ks0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", ks0Var.h);
                jSONObject.put("mime", ks0Var.e);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

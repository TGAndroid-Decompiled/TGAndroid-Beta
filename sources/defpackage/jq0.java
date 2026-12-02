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
public final class jq0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public iq0 f;

    public jq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    iq0 iq0Var = new iq0(this, new JSONObject(str));
                    File file = iq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(iq0Var);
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

    public static jq0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        jq0 jq0Var = (jq0) hashMap.get(pair);
        if (jq0Var == null) {
            jq0 jq0Var2 = new jq0(context, i, j);
            hashMap.put(pair, jq0Var2);
            return jq0Var2;
        }
        return jq0Var;
    }

    public final void b(String str, String str2) {
        iq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        iq0 iq0Var = new iq0(this, str, str2);
        this.f = iq0Var;
        iq0Var.l = false;
        this.e.add(iq0Var);
        f();
        e();
    }

    public final iq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            iq0 iq0Var = (iq0) obj;
            if (TextUtils.equals(iq0Var.b, str) && iq0Var.h) {
                return iq0Var;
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
            iq0 iq0Var = (iq0) obj;
            iq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", iq0Var.b);
                jSONObject.put("file_name", iq0Var.c);
                jSONObject.put("size", iq0Var.g);
                File file = iq0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", iq0Var.h);
                jSONObject.put("mime", iq0Var.e);
            } catch (Exception e) {
                ve4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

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
public final class vq0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public uq0 f;

    public vq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    uq0 uq0Var = new uq0(this, new JSONObject(str));
                    File file = uq0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(uq0Var);
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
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

    public static vq0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        vq0 vq0Var = (vq0) hashMap.get(pair);
        if (vq0Var == null) {
            vq0 vq0Var2 = new vq0(context, i, j);
            hashMap.put(pair, vq0Var2);
            return vq0Var2;
        }
        return vq0Var;
    }

    public final void b(String str, String str2) {
        uq0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        uq0 uq0Var = new uq0(this, str, str2);
        this.f = uq0Var;
        uq0Var.l = false;
        this.e.add(uq0Var);
        f();
        e();
    }

    public final uq0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uq0 uq0Var = (uq0) obj;
            if (TextUtils.equals(uq0Var.b, str) && uq0Var.h) {
                return uq0Var;
            }
        }
        return null;
    }

    public final void e() {
        uv7.f(this.b).k(uv7.N3, new Object[0]);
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
            uq0 uq0Var = (uq0) obj;
            uq0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", uq0Var.b);
                jSONObject.put("file_name", uq0Var.c);
                jSONObject.put("size", uq0Var.g);
                File file = uq0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", uq0Var.h);
                jSONObject.put("mime", uq0Var.e);
            } catch (Exception e) {
                cg4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}

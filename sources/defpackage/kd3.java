package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class kd3 {
    public final kl5 a;
    public final HashMap b;
    public final boolean c;
    public final ld3 d;

    public kd3(ld3 ld3Var, kl5 kl5Var, boolean z) {
        this.d = ld3Var;
        this.a = kl5Var;
        HashMap hashMap = new HashMap();
        ufc n = kl5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) kl5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new jd3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        jd3Var.r = SystemClock.elapsedRealtime() + j;
        ld3 ld3Var = this.d;
        ok5 ok5Var = ld3Var.y;
        if (((ok5Var == null || !ok5Var.k || str != null) && f(str, false)) || ((uri2 = ld3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        is5 is5Var = ld3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < is5Var.size(); i++) {
            Uri b = ((kl5) is5Var.get(i)).b();
            kd3 kd3Var = (kd3) ld3Var.d.get(b);
            kd3Var.getClass();
            if (!kd3Var.c(elapsedRealtime, b)) {
                ld3Var.I = b;
                kd3Var.d(b, ld3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final zk5 b(Uri uri) {
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        return jd3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        if (j <= jd3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        jd3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        if (z) {
            uri2 = jd3Var.a();
        } else {
            uri2 = jd3Var.a;
        }
        jd3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        kl5 kl5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (jd3 jd3Var : hashMap.values()) {
                if (jd3Var.b.contains(str)) {
                    jd3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    jd3 jd3Var2 = (jd3) it.next();
                    if (!jd3Var2.b.contains(kl5Var.d) && elapsedRealtime > jd3Var2.r) {
                        str = (String) jd3Var2.b.iterator().next();
                        break;
                    }
                } else {
                    str = null;
                    break;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = kl5Var.b();
        v2f.p(kl5Var.b.containsKey(str));
        kl5Var.d = str;
        Uri b2 = kl5Var.b();
        ld3 ld3Var = this.d;
        if (b.equals(ld3Var.I)) {
            ld3Var.h(b2, z);
        }
        jd3 jd3Var3 = (jd3) hashMap.get(b);
        jd3Var3.getClass();
        jd3 jd3Var4 = (jd3) hashMap.get(b2);
        jd3Var4.getClass();
        jd3Var4.x = jd3Var3.x;
        jd3Var3.x = false;
        return true;
    }
}

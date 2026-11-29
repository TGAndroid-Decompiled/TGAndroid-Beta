package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class tc3 {
    public final kj5 a;
    public final HashMap b;
    public final boolean c;
    public final uc3 d;

    public tc3(uc3 uc3Var, kj5 kj5Var, boolean z) {
        this.d = uc3Var;
        this.a = kj5Var;
        HashMap hashMap = new HashMap();
        xcc n = kj5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) kj5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new sc3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        kze.p(hashMap.containsKey(uri));
        sc3 sc3Var = (sc3) hashMap.get(uri);
        sc3Var.getClass();
        sc3Var.r = SystemClock.elapsedRealtime() + j;
        uc3 uc3Var = this.d;
        oi5 oi5Var = uc3Var.y;
        if (((oi5Var == null || !oi5Var.k || str != null) && f(str, false)) || ((uri2 = uc3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        kq5 kq5Var = uc3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < kq5Var.size(); i++) {
            Uri b = ((kj5) kq5Var.get(i)).b();
            tc3 tc3Var = (tc3) uc3Var.d.get(b);
            tc3Var.getClass();
            if (!tc3Var.c(elapsedRealtime, b)) {
                uc3Var.I = b;
                tc3Var.d(b, uc3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final zi5 b(Uri uri) {
        HashMap hashMap = this.b;
        kze.p(hashMap.containsKey(uri));
        sc3 sc3Var = (sc3) hashMap.get(uri);
        sc3Var.getClass();
        return sc3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        kze.p(hashMap.containsKey(uri));
        sc3 sc3Var = (sc3) hashMap.get(uri);
        sc3Var.getClass();
        if (j <= sc3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        kze.p(hashMap.containsKey(uri));
        sc3 sc3Var = (sc3) hashMap.get(uri);
        sc3Var.getClass();
        sc3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        kze.p(hashMap.containsKey(uri));
        sc3 sc3Var = (sc3) hashMap.get(uri);
        sc3Var.getClass();
        if (z) {
            uri2 = sc3Var.a();
        } else {
            uri2 = sc3Var.a;
        }
        sc3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        kj5 kj5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (sc3 sc3Var : hashMap.values()) {
                if (sc3Var.b.contains(str)) {
                    sc3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    sc3 sc3Var2 = (sc3) it.next();
                    if (!sc3Var2.b.contains(kj5Var.d) && elapsedRealtime > sc3Var2.r) {
                        str = (String) sc3Var2.b.iterator().next();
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
        Uri b = kj5Var.b();
        kze.p(kj5Var.b.containsKey(str));
        kj5Var.d = str;
        Uri b2 = kj5Var.b();
        uc3 uc3Var = this.d;
        if (b.equals(uc3Var.I)) {
            uc3Var.h(b2, z);
        }
        sc3 sc3Var3 = (sc3) hashMap.get(b);
        sc3Var3.getClass();
        sc3 sc3Var4 = (sc3) hashMap.get(b2);
        sc3Var4.getClass();
        sc3Var4.x = sc3Var3.x;
        sc3Var3.x = false;
        return true;
    }
}

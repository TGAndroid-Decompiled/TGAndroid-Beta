package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class ee3 {
    public final fo5 a;
    public final HashMap b;
    public final boolean c;
    public final fe3 d;

    public ee3(fe3 fe3Var, fo5 fo5Var, boolean z) {
        this.d = fe3Var;
        this.a = fo5Var;
        HashMap hashMap = new HashMap();
        s8f n = fo5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) fo5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new de3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        de3Var.r = SystemClock.elapsedRealtime() + j;
        fe3 fe3Var = this.d;
        jn5 jn5Var = fe3Var.y;
        if (((jn5Var == null || !jn5Var.k || str != null) && f(str, false)) || ((uri2 = fe3Var.L) != null && !uri.equals(uri2))) {
            return true;
        }
        fv5 fv5Var = fe3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < fv5Var.size(); i++) {
            Uri b = ((fo5) fv5Var.get(i)).b();
            ee3 ee3Var = (ee3) fe3Var.d.get(b);
            ee3Var.getClass();
            if (!ee3Var.c(elapsedRealtime, b)) {
                fe3Var.L = b;
                ee3Var.d(b, fe3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final un5 b(Uri uri) {
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        return de3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        if (j <= de3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        de3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        if (z) {
            uri2 = de3Var.a();
        } else {
            uri2 = de3Var.a;
        }
        de3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fo5 fo5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (de3 de3Var : hashMap.values()) {
                if (de3Var.b.contains(str)) {
                    de3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    de3 de3Var2 = (de3) it.next();
                    if (!de3Var2.b.contains(fo5Var.d) && elapsedRealtime > de3Var2.r) {
                        str = (String) de3Var2.b.iterator().next();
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
        Uri b = fo5Var.b();
        wyh.q(fo5Var.b.containsKey(str));
        fo5Var.d = str;
        Uri b2 = fo5Var.b();
        fe3 fe3Var = this.d;
        if (b.equals(fe3Var.L)) {
            fe3Var.h(b2, z);
        }
        de3 de3Var3 = (de3) hashMap.get(b);
        de3Var3.getClass();
        de3 de3Var4 = (de3) hashMap.get(b2);
        de3Var4.getClass();
        de3Var4.x = de3Var3.x;
        de3Var3.x = false;
        return true;
    }
}

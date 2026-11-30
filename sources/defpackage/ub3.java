package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class ub3 {
    public final pi5 a;
    public final HashMap b;
    public final boolean c;
    public final vb3 d;

    public ub3(vb3 vb3Var, pi5 pi5Var, boolean z) {
        this.d = vb3Var;
        this.a = pi5Var;
        HashMap hashMap = new HashMap();
        mcc n = pi5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) pi5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new tb3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        yye.p(hashMap.containsKey(uri));
        tb3 tb3Var = (tb3) hashMap.get(uri);
        tb3Var.getClass();
        tb3Var.r = SystemClock.elapsedRealtime() + j;
        vb3 vb3Var = this.d;
        th5 th5Var = vb3Var.y;
        if (((th5Var == null || !th5Var.k || str != null) && f(str, false)) || ((uri2 = vb3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        op5 op5Var = vb3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < op5Var.size(); i++) {
            Uri b = ((pi5) op5Var.get(i)).b();
            ub3 ub3Var = (ub3) vb3Var.d.get(b);
            ub3Var.getClass();
            if (!ub3Var.c(elapsedRealtime, b)) {
                vb3Var.I = b;
                ub3Var.d(b, vb3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final ei5 b(Uri uri) {
        HashMap hashMap = this.b;
        yye.p(hashMap.containsKey(uri));
        tb3 tb3Var = (tb3) hashMap.get(uri);
        tb3Var.getClass();
        return tb3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        yye.p(hashMap.containsKey(uri));
        tb3 tb3Var = (tb3) hashMap.get(uri);
        tb3Var.getClass();
        if (j <= tb3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        yye.p(hashMap.containsKey(uri));
        tb3 tb3Var = (tb3) hashMap.get(uri);
        tb3Var.getClass();
        tb3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        yye.p(hashMap.containsKey(uri));
        tb3 tb3Var = (tb3) hashMap.get(uri);
        tb3Var.getClass();
        if (z) {
            uri2 = tb3Var.a();
        } else {
            uri2 = tb3Var.a;
        }
        tb3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        pi5 pi5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (tb3 tb3Var : hashMap.values()) {
                if (tb3Var.b.contains(str)) {
                    tb3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    tb3 tb3Var2 = (tb3) it.next();
                    if (!tb3Var2.b.contains(pi5Var.d) && elapsedRealtime > tb3Var2.r) {
                        str = (String) tb3Var2.b.iterator().next();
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
        Uri b = pi5Var.b();
        yye.p(pi5Var.b.containsKey(str));
        pi5Var.d = str;
        Uri b2 = pi5Var.b();
        vb3 vb3Var = this.d;
        if (b.equals(vb3Var.I)) {
            vb3Var.i(b2, z);
        }
        tb3 tb3Var3 = (tb3) hashMap.get(b);
        tb3Var3.getClass();
        tb3 tb3Var4 = (tb3) hashMap.get(b2);
        tb3Var4.getClass();
        tb3Var4.x = tb3Var3.x;
        tb3Var3.x = false;
        return true;
    }
}

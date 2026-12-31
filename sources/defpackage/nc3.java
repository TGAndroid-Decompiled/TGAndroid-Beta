package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class nc3 {
    public final bl5 a;
    public final HashMap b;
    public final boolean c;
    public final oc3 d;

    public nc3(oc3 oc3Var, bl5 bl5Var, boolean z) {
        this.d = oc3Var;
        this.a = bl5Var;
        HashMap hashMap = new HashMap();
        vgf n = bl5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) bl5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new mc3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        a7i.q(hashMap.containsKey(uri));
        mc3 mc3Var = (mc3) hashMap.get(uri);
        mc3Var.getClass();
        mc3Var.r = SystemClock.elapsedRealtime() + j;
        oc3 oc3Var = this.d;
        fk5 fk5Var = oc3Var.y;
        if (((fk5Var == null || !fk5Var.k || str != null) && f(str, false)) || ((uri2 = oc3Var.L) != null && !uri.equals(uri2))) {
            return true;
        }
        vr5 vr5Var = oc3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < vr5Var.size(); i++) {
            Uri b = ((bl5) vr5Var.get(i)).b();
            nc3 nc3Var = (nc3) oc3Var.d.get(b);
            nc3Var.getClass();
            if (!nc3Var.c(elapsedRealtime, b)) {
                oc3Var.L = b;
                nc3Var.d(b, oc3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final qk5 b(Uri uri) {
        HashMap hashMap = this.b;
        a7i.q(hashMap.containsKey(uri));
        mc3 mc3Var = (mc3) hashMap.get(uri);
        mc3Var.getClass();
        return mc3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        a7i.q(hashMap.containsKey(uri));
        mc3 mc3Var = (mc3) hashMap.get(uri);
        mc3Var.getClass();
        if (j <= mc3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        a7i.q(hashMap.containsKey(uri));
        mc3 mc3Var = (mc3) hashMap.get(uri);
        mc3Var.getClass();
        mc3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        a7i.q(hashMap.containsKey(uri));
        mc3 mc3Var = (mc3) hashMap.get(uri);
        mc3Var.getClass();
        if (z) {
            uri2 = mc3Var.a();
        } else {
            uri2 = mc3Var.a;
        }
        mc3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        bl5 bl5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (mc3 mc3Var : hashMap.values()) {
                if (mc3Var.b.contains(str)) {
                    mc3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    mc3 mc3Var2 = (mc3) it.next();
                    if (!mc3Var2.b.contains(bl5Var.d) && elapsedRealtime > mc3Var2.r) {
                        str = (String) mc3Var2.b.iterator().next();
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
        Uri b = bl5Var.b();
        a7i.q(bl5Var.b.containsKey(str));
        bl5Var.d = str;
        Uri b2 = bl5Var.b();
        oc3 oc3Var = this.d;
        if (b.equals(oc3Var.L)) {
            oc3Var.h(b2, z);
        }
        mc3 mc3Var3 = (mc3) hashMap.get(b);
        mc3Var3.getClass();
        mc3 mc3Var4 = (mc3) hashMap.get(b2);
        mc3Var4.getClass();
        mc3Var4.x = mc3Var3.x;
        mc3Var3.x = false;
        return true;
    }
}

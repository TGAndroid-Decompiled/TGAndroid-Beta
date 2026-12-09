package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class vd3 {
    public final dn5 a;
    public final HashMap b;
    public final boolean c;
    public final wd3 d;

    public vd3(wd3 wd3Var, dn5 dn5Var, boolean z) {
        this.d = wd3Var;
        this.a = dn5Var;
        HashMap hashMap = new HashMap();
        lic n = dn5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) dn5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new ud3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        p5f.p(hashMap.containsKey(uri));
        ud3 ud3Var = (ud3) hashMap.get(uri);
        ud3Var.getClass();
        ud3Var.r = SystemClock.elapsedRealtime() + j;
        wd3 wd3Var = this.d;
        hm5 hm5Var = wd3Var.y;
        if (((hm5Var == null || !hm5Var.k || str != null) && f(str, false)) || ((uri2 = wd3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        cu5 cu5Var = wd3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < cu5Var.size(); i++) {
            Uri b = ((dn5) cu5Var.get(i)).b();
            vd3 vd3Var = (vd3) wd3Var.d.get(b);
            vd3Var.getClass();
            if (!vd3Var.c(elapsedRealtime, b)) {
                wd3Var.I = b;
                vd3Var.d(b, wd3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final sm5 b(Uri uri) {
        HashMap hashMap = this.b;
        p5f.p(hashMap.containsKey(uri));
        ud3 ud3Var = (ud3) hashMap.get(uri);
        ud3Var.getClass();
        return ud3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        p5f.p(hashMap.containsKey(uri));
        ud3 ud3Var = (ud3) hashMap.get(uri);
        ud3Var.getClass();
        if (j <= ud3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        p5f.p(hashMap.containsKey(uri));
        ud3 ud3Var = (ud3) hashMap.get(uri);
        ud3Var.getClass();
        ud3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        p5f.p(hashMap.containsKey(uri));
        ud3 ud3Var = (ud3) hashMap.get(uri);
        ud3Var.getClass();
        if (z) {
            uri2 = ud3Var.a();
        } else {
            uri2 = ud3Var.a;
        }
        ud3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        dn5 dn5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (ud3 ud3Var : hashMap.values()) {
                if (ud3Var.b.contains(str)) {
                    ud3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    ud3 ud3Var2 = (ud3) it.next();
                    if (!ud3Var2.b.contains(dn5Var.d) && elapsedRealtime > ud3Var2.r) {
                        str = (String) ud3Var2.b.iterator().next();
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
        Uri b = dn5Var.b();
        p5f.p(dn5Var.b.containsKey(str));
        dn5Var.d = str;
        Uri b2 = dn5Var.b();
        wd3 wd3Var = this.d;
        if (b.equals(wd3Var.I)) {
            wd3Var.i(b2, z);
        }
        ud3 ud3Var3 = (ud3) hashMap.get(b);
        ud3Var3.getClass();
        ud3 ud3Var4 = (ud3) hashMap.get(b2);
        ud3Var4.getClass();
        ud3Var4.x = ud3Var3.x;
        ud3Var3.x = false;
        return true;
    }
}

package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class cg3 {
    public final us5 a;
    public final HashMap b;
    public final boolean c;
    public final dg3 d;

    public cg3(dg3 dg3Var, us5 us5Var, boolean z) {
        this.d = dg3Var;
        this.a = us5Var;
        HashMap hashMap = new HashMap();
        xsc n = us5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) us5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new bg3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        nif.q(hashMap.containsKey(uri));
        bg3 bg3Var = (bg3) hashMap.get(uri);
        bg3Var.getClass();
        bg3Var.r = SystemClock.elapsedRealtime() + j;
        dg3 dg3Var = this.d;
        yr5 yr5Var = dg3Var.y;
        if (((yr5Var == null || !yr5Var.k || str != null) && f(str, false)) || ((uri2 = dg3Var.L) != null && !uri.equals(uri2))) {
            return true;
        }
        uz5 uz5Var = dg3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < uz5Var.size(); i++) {
            Uri b = ((us5) uz5Var.get(i)).b();
            cg3 cg3Var = (cg3) dg3Var.d.get(b);
            cg3Var.getClass();
            if (!cg3Var.c(elapsedRealtime, b)) {
                dg3Var.L = b;
                cg3Var.d(b, dg3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final js5 b(Uri uri) {
        HashMap hashMap = this.b;
        nif.q(hashMap.containsKey(uri));
        bg3 bg3Var = (bg3) hashMap.get(uri);
        bg3Var.getClass();
        return bg3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        nif.q(hashMap.containsKey(uri));
        bg3 bg3Var = (bg3) hashMap.get(uri);
        bg3Var.getClass();
        if (j <= bg3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        nif.q(hashMap.containsKey(uri));
        bg3 bg3Var = (bg3) hashMap.get(uri);
        bg3Var.getClass();
        bg3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        nif.q(hashMap.containsKey(uri));
        bg3 bg3Var = (bg3) hashMap.get(uri);
        bg3Var.getClass();
        if (z) {
            uri2 = bg3Var.a();
        } else {
            uri2 = bg3Var.a;
        }
        bg3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        us5 us5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (bg3 bg3Var : hashMap.values()) {
                if (bg3Var.b.contains(str)) {
                    bg3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    bg3 bg3Var2 = (bg3) it.next();
                    if (!bg3Var2.b.contains(us5Var.d) && elapsedRealtime > bg3Var2.r) {
                        str = (String) bg3Var2.b.iterator().next();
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
        Uri b = us5Var.b();
        nif.q(us5Var.b.containsKey(str));
        us5Var.d = str;
        Uri b2 = us5Var.b();
        dg3 dg3Var = this.d;
        if (b.equals(dg3Var.L)) {
            dg3Var.h(b2, z);
        }
        bg3 bg3Var3 = (bg3) hashMap.get(b);
        bg3Var3.getClass();
        bg3 bg3Var4 = (bg3) hashMap.get(b2);
        bg3Var4.getClass();
        bg3Var4.x = bg3Var3.x;
        bg3Var3.x = false;
        return true;
    }
}

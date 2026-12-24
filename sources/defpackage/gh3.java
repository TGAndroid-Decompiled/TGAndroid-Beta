package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class gh3 {
    public final bu5 a;
    public final HashMap b;
    public final boolean c;
    public final hh3 d;

    public gh3(hh3 hh3Var, bu5 bu5Var, boolean z) {
        this.d = hh3Var;
        this.a = bu5Var;
        HashMap hashMap = new HashMap();
        fvc n = bu5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) bu5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new fh3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        alf.q(hashMap.containsKey(uri));
        fh3 fh3Var = (fh3) hashMap.get(uri);
        fh3Var.getClass();
        fh3Var.r = SystemClock.elapsedRealtime() + j;
        hh3 hh3Var = this.d;
        ft5 ft5Var = hh3Var.y;
        if (((ft5Var == null || !ft5Var.k || str != null) && f(str, false)) || ((uri2 = hh3Var.L) != null && !uri.equals(uri2))) {
            return true;
        }
        b16 b16Var = hh3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < b16Var.size(); i++) {
            Uri b = ((bu5) b16Var.get(i)).b();
            gh3 gh3Var = (gh3) hh3Var.d.get(b);
            gh3Var.getClass();
            if (!gh3Var.c(elapsedRealtime, b)) {
                hh3Var.L = b;
                gh3Var.d(b, hh3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final qt5 b(Uri uri) {
        HashMap hashMap = this.b;
        alf.q(hashMap.containsKey(uri));
        fh3 fh3Var = (fh3) hashMap.get(uri);
        fh3Var.getClass();
        return fh3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        alf.q(hashMap.containsKey(uri));
        fh3 fh3Var = (fh3) hashMap.get(uri);
        fh3Var.getClass();
        if (j <= fh3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        alf.q(hashMap.containsKey(uri));
        fh3 fh3Var = (fh3) hashMap.get(uri);
        fh3Var.getClass();
        fh3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        alf.q(hashMap.containsKey(uri));
        fh3 fh3Var = (fh3) hashMap.get(uri);
        fh3Var.getClass();
        if (z) {
            uri2 = fh3Var.a();
        } else {
            uri2 = fh3Var.a;
        }
        fh3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        bu5 bu5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (fh3 fh3Var : hashMap.values()) {
                if (fh3Var.b.contains(str)) {
                    fh3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    fh3 fh3Var2 = (fh3) it.next();
                    if (!fh3Var2.b.contains(bu5Var.d) && elapsedRealtime > fh3Var2.r) {
                        str = (String) fh3Var2.b.iterator().next();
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
        Uri b = bu5Var.b();
        alf.q(bu5Var.b.containsKey(str));
        bu5Var.d = str;
        Uri b2 = bu5Var.b();
        hh3 hh3Var = this.d;
        if (b.equals(hh3Var.L)) {
            hh3Var.h(b2, z);
        }
        fh3 fh3Var3 = (fh3) hashMap.get(b);
        fh3Var3.getClass();
        fh3 fh3Var4 = (fh3) hashMap.get(b2);
        fh3Var4.getClass();
        fh3Var4.x = fh3Var3.x;
        fh3Var3.x = false;
        return true;
    }
}

package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class ce3 {
    public final no5 a;
    public final HashMap b;
    public final boolean c;
    public final de3 d;

    public ce3(de3 de3Var, no5 no5Var, boolean z) {
        this.d = de3Var;
        this.a = no5Var;
        HashMap hashMap = new HashMap();
        xmc n = no5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) no5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new be3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        be3Var.r = SystemClock.elapsedRealtime() + j;
        de3 de3Var = this.d;
        rn5 rn5Var = de3Var.y;
        if (((rn5Var == null || !rn5Var.k || str != null) && f(str, false)) || ((uri2 = de3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        lv5 lv5Var = de3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < lv5Var.size(); i++) {
            Uri b = ((no5) lv5Var.get(i)).b();
            ce3 ce3Var = (ce3) de3Var.d.get(b);
            ce3Var.getClass();
            if (!ce3Var.c(elapsedRealtime, b)) {
                de3Var.I = b;
                ce3Var.d(b, de3Var.e(b));
                return true;
            }
        }
        return false;
    }

    public final co5 b(Uri uri) {
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        return be3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        if (j <= be3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        be3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        if (z) {
            uri2 = be3Var.a();
        } else {
            uri2 = be3Var.a;
        }
        be3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        no5 no5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (be3 be3Var : hashMap.values()) {
                if (be3Var.b.contains(str)) {
                    be3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    be3 be3Var2 = (be3) it.next();
                    if (!be3Var2.b.contains(no5Var.d) && elapsedRealtime > be3Var2.r) {
                        str = (String) be3Var2.b.iterator().next();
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
        Uri b = no5Var.b();
        vaf.p(no5Var.b.containsKey(str));
        no5Var.d = str;
        Uri b2 = no5Var.b();
        de3 de3Var = this.d;
        if (b.equals(de3Var.I)) {
            de3Var.i(b2, z);
        }
        be3 be3Var3 = (be3) hashMap.get(b);
        be3Var3.getClass();
        be3 be3Var4 = (be3) hashMap.get(b2);
        be3Var4.getClass();
        be3Var4.x = be3Var3.x;
        be3Var3.x = false;
        return true;
    }
}

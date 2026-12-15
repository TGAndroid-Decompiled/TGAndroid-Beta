package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class he3 {
    public final co5 a;
    public final HashMap b;
    public final boolean c;
    public final ie3 d;

    public he3(ie3 ie3Var, co5 co5Var, boolean z) {
        this.d = ie3Var;
        this.a = co5Var;
        HashMap hashMap = new HashMap();
        fkc n = co5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) co5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new ge3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        o7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.r = SystemClock.elapsedRealtime() + j;
        ie3 ie3Var = this.d;
        gn5 gn5Var = ie3Var.y;
        if (((gn5Var == null || !gn5Var.k || str != null) && f(str, false)) || ((uri2 = ie3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        bv5 bv5Var = ie3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < bv5Var.size(); i++) {
            Uri b = ((co5) bv5Var.get(i)).b();
            he3 he3Var = (he3) ie3Var.d.get(b);
            he3Var.getClass();
            if (!he3Var.c(elapsedRealtime, b)) {
                ie3Var.I = b;
                he3Var.d(b, ie3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final rn5 b(Uri uri) {
        HashMap hashMap = this.b;
        o7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        return ge3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        o7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        if (j <= ge3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        o7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        o7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        if (z) {
            uri2 = ge3Var.a();
        } else {
            uri2 = ge3Var.a;
        }
        ge3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        co5 co5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (ge3 ge3Var : hashMap.values()) {
                if (ge3Var.b.contains(str)) {
                    ge3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    ge3 ge3Var2 = (ge3) it.next();
                    if (!ge3Var2.b.contains(co5Var.d) && elapsedRealtime > ge3Var2.r) {
                        str = (String) ge3Var2.b.iterator().next();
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
        Uri b = co5Var.b();
        o7f.p(co5Var.b.containsKey(str));
        co5Var.d = str;
        Uri b2 = co5Var.b();
        ie3 ie3Var = this.d;
        if (b.equals(ie3Var.I)) {
            ie3Var.h(b2, z);
        }
        ge3 ge3Var3 = (ge3) hashMap.get(b);
        ge3Var3.getClass();
        ge3 ge3Var4 = (ge3) hashMap.get(b2);
        ge3Var4.getClass();
        ge3Var4.x = ge3Var3.x;
        ge3Var3.x = false;
        return true;
    }
}

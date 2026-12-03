package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class ld3 {
    public final ml5 a;
    public final HashMap b;
    public final boolean c;
    public final md3 d;

    public ld3(md3 md3Var, ml5 ml5Var, boolean z) {
        this.d = md3Var;
        this.a = ml5Var;
        HashMap hashMap = new HashMap();
        vfc n = ml5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) ml5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new kd3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        kd3 kd3Var = (kd3) hashMap.get(uri);
        kd3Var.getClass();
        kd3Var.r = SystemClock.elapsedRealtime() + j;
        md3 md3Var = this.d;
        qk5 qk5Var = md3Var.y;
        if (((qk5Var == null || !qk5Var.k || str != null) && f(str, false)) || ((uri2 = md3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        ks5 ks5Var = md3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < ks5Var.size(); i++) {
            Uri b = ((ml5) ks5Var.get(i)).b();
            ld3 ld3Var = (ld3) md3Var.d.get(b);
            ld3Var.getClass();
            if (!ld3Var.c(elapsedRealtime, b)) {
                md3Var.I = b;
                ld3Var.d(b, md3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final bl5 b(Uri uri) {
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        kd3 kd3Var = (kd3) hashMap.get(uri);
        kd3Var.getClass();
        return kd3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        kd3 kd3Var = (kd3) hashMap.get(uri);
        kd3Var.getClass();
        if (j <= kd3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        kd3 kd3Var = (kd3) hashMap.get(uri);
        kd3Var.getClass();
        kd3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        v2f.p(hashMap.containsKey(uri));
        kd3 kd3Var = (kd3) hashMap.get(uri);
        kd3Var.getClass();
        if (z) {
            uri2 = kd3Var.a();
        } else {
            uri2 = kd3Var.a;
        }
        kd3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ml5 ml5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (kd3 kd3Var : hashMap.values()) {
                if (kd3Var.b.contains(str)) {
                    kd3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    kd3 kd3Var2 = (kd3) it.next();
                    if (!kd3Var2.b.contains(ml5Var.d) && elapsedRealtime > kd3Var2.r) {
                        str = (String) kd3Var2.b.iterator().next();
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
        Uri b = ml5Var.b();
        v2f.p(ml5Var.b.containsKey(str));
        ml5Var.d = str;
        Uri b2 = ml5Var.b();
        md3 md3Var = this.d;
        if (b.equals(md3Var.I)) {
            md3Var.h(b2, z);
        }
        kd3 kd3Var3 = (kd3) hashMap.get(b);
        kd3Var3.getClass();
        kd3 kd3Var4 = (kd3) hashMap.get(b2);
        kd3Var4.getClass();
        kd3Var4.x = kd3Var3.x;
        kd3Var3.x = false;
        return true;
    }
}

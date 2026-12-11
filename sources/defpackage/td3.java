package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class td3 {
    public final cn5 a;
    public final HashMap b;
    public final boolean c;
    public final ud3 d;

    public td3(ud3 ud3Var, cn5 cn5Var, boolean z) {
        this.d = ud3Var;
        this.a = cn5Var;
        HashMap hashMap = new HashMap();
        bic n = cn5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) cn5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new sd3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        g5f.p(hashMap.containsKey(uri));
        sd3 sd3Var = (sd3) hashMap.get(uri);
        sd3Var.getClass();
        sd3Var.r = SystemClock.elapsedRealtime() + j;
        ud3 ud3Var = this.d;
        gm5 gm5Var = ud3Var.y;
        if (((gm5Var == null || !gm5Var.k || str != null) && f(str, false)) || ((uri2 = ud3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        bu5 bu5Var = ud3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < bu5Var.size(); i++) {
            Uri b = ((cn5) bu5Var.get(i)).b();
            td3 td3Var = (td3) ud3Var.d.get(b);
            td3Var.getClass();
            if (!td3Var.c(elapsedRealtime, b)) {
                ud3Var.I = b;
                td3Var.d(b, ud3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final rm5 b(Uri uri) {
        HashMap hashMap = this.b;
        g5f.p(hashMap.containsKey(uri));
        sd3 sd3Var = (sd3) hashMap.get(uri);
        sd3Var.getClass();
        return sd3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        g5f.p(hashMap.containsKey(uri));
        sd3 sd3Var = (sd3) hashMap.get(uri);
        sd3Var.getClass();
        if (j <= sd3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        g5f.p(hashMap.containsKey(uri));
        sd3 sd3Var = (sd3) hashMap.get(uri);
        sd3Var.getClass();
        sd3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        g5f.p(hashMap.containsKey(uri));
        sd3 sd3Var = (sd3) hashMap.get(uri);
        sd3Var.getClass();
        if (z) {
            uri2 = sd3Var.a();
        } else {
            uri2 = sd3Var.a;
        }
        sd3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        cn5 cn5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (sd3 sd3Var : hashMap.values()) {
                if (sd3Var.b.contains(str)) {
                    sd3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    sd3 sd3Var2 = (sd3) it.next();
                    if (!sd3Var2.b.contains(cn5Var.d) && elapsedRealtime > sd3Var2.r) {
                        str = (String) sd3Var2.b.iterator().next();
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
        Uri b = cn5Var.b();
        g5f.p(cn5Var.b.containsKey(str));
        cn5Var.d = str;
        Uri b2 = cn5Var.b();
        ud3 ud3Var = this.d;
        if (b.equals(ud3Var.I)) {
            ud3Var.i(b2, z);
        }
        sd3 sd3Var3 = (sd3) hashMap.get(b);
        sd3Var3.getClass();
        sd3 sd3Var4 = (sd3) hashMap.get(b2);
        sd3Var4.getClass();
        sd3Var4.x = sd3Var3.x;
        sd3Var3.x = false;
        return true;
    }
}

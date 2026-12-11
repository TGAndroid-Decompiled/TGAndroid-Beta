package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class b40 {
    public final p40 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public b40(Context context, File file, ft6 ft6Var) {
        k40 k40Var = new k40(context, (byte) 0);
        k40Var.c = file;
        m40 m40Var = (m40) qqd.a.a();
        if (m40Var != null) {
            k40Var.d = m40Var;
            k40Var.a = false;
            k40Var.e = new w27(this, ft6Var, (byte) 5);
            k40Var.f = new jj2(this, ft6Var, false, (byte) 6);
            k40Var.g = new psf((byte) 13);
            this.b = new p40(k40Var);
            return;
        }
        ih6.i("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        p40 p40Var = this.b;
        p40Var.getClass();
        p40.s();
        t30 t30Var = null;
        byte[] bArr = null;
        t30Var = null;
        t30Var = null;
        t30Var = null;
        t30Var = null;
        if (p40Var.G == 5 && p40Var.z != null && p40Var.r == 0 && p40Var.s == p40Var.k()) {
            p40Var.r();
            n40 n40Var = p40Var.z;
            long k = p40Var.k();
            long length = n40Var.b.length();
            p40Var.a(n40Var, length);
            synchronized (p40Var.l) {
                if (n40Var.d && !n40Var.e) {
                    n40Var.e = true;
                    p40Var.k.execute(new f40(p40Var, n40Var, length, k, (byte) 2));
                    File file = n40Var.b;
                    byte[] bArr2 = p40Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    p40Var.C = new t30(file, k, bArr);
                    p40Var.u(8);
                    p40Var.c();
                    p40Var.v();
                    p40Var.m("detached_preview");
                    t30Var = p40Var.C;
                }
            }
        }
        if (t30Var == null) {
            return false;
        }
        this.b.q();
        this.h = true;
        return true;
    }

    public final boolean b() {
        p40 p40Var = this.b;
        p40Var.getClass();
        p40.s();
        if (p40Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c(long j, File file) {
        p40 p40Var = this.b;
        p40Var.getClass();
        p40.s();
        if (p40Var.G != 1 || j <= 0 || !file.isFile() || !p40Var.g()) {
            return false;
        }
        x30 x30Var = p40Var.h;
        x30Var.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (p40Var.m) {
            p40Var.m.add(file);
        }
        long j2 = p40Var.t;
        p40Var.t = 1 + j2;
        n40 n40Var = new n40(j2, file);
        n40Var.c = file.length();
        synchronized (p40Var.l) {
            p40Var.z = n40Var;
            p40Var.k.execute(new c40(p40Var, n40Var, file, (byte) 0));
        }
        long j3 = (j * 48000) / 1000;
        p40Var.p = j3;
        p40Var.r = 0L;
        p40Var.s = p40.t(j3);
        p40Var.u(4);
        p40Var.p();
        return true;
    }
}

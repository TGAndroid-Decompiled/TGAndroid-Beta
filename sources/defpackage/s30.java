package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class s30 {
    public final f40 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public s30(Context context, File file, sr6 sr6Var) {
        a40 a40Var = new a40(context, (byte) 0);
        a40Var.c = file;
        c40 c40Var = (c40) kod.c.a();
        if (c40Var != null) {
            a40Var.d = c40Var;
            a40Var.a = false;
            a40Var.e = new o17(this, sr6Var, (byte) 5);
            a40Var.f = new bj2(this, sr6Var, false, (byte) 6);
            a40Var.g = new jqf((byte) 13);
            this.b = new f40(a40Var);
            return;
        }
        pf6.i("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        f40 f40Var = this.b;
        f40Var.getClass();
        f40.q();
        k30 k30Var = null;
        byte[] bArr = null;
        k30Var = null;
        k30Var = null;
        k30Var = null;
        k30Var = null;
        if (f40Var.G == 5 && f40Var.z != null && f40Var.r == 0 && f40Var.s == f40Var.j()) {
            f40Var.p();
            d40 d40Var = f40Var.z;
            long j = f40Var.j();
            long length = d40Var.b.length();
            f40Var.a(d40Var, length);
            synchronized (f40Var.l) {
                if (d40Var.d && !d40Var.e) {
                    d40Var.e = true;
                    f40Var.k.execute(new t30(f40Var, d40Var, length, j, (byte) 0));
                    File file = d40Var.b;
                    byte[] bArr2 = f40Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    f40Var.C = new k30(file, j, bArr);
                    f40Var.s(8);
                    f40Var.c();
                    f40Var.t();
                    f40Var.l("detached_preview");
                    k30Var = f40Var.C;
                }
            }
        }
        if (k30Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        f40 f40Var = this.b;
        f40Var.getClass();
        f40.q();
        if (f40Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        f40 f40Var = this.b;
        f40Var.getClass();
        f40.q();
        if (f40Var.G != 1) {
            return false;
        }
        File file = f40Var.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            f40Var.h.b("start requested");
            f40Var.d();
            f40Var.s(2);
            f40Var.u(0L, -1L, null);
            return true;
        }
        f40Var.g(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }
}

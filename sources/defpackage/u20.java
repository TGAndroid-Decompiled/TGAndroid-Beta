package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class u20 {
    public final h30 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public u20(Context context, File file, aq6 aq6Var) {
        c30 c30Var = new c30(context, (byte) 0);
        c30Var.c = file;
        e30 e30Var = (e30) gmd.c.a();
        if (e30Var != null) {
            c30Var.d = e30Var;
            c30Var.a = false;
            c30Var.e = new vz6(this, aq6Var, (byte) 5);
            c30Var.f = new uh2(this, aq6Var, false, (byte) 6);
            c30Var.g = new hof((byte) 13);
            this.b = new h30(c30Var);
            return;
        }
        wd6.i("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        h30 h30Var = this.b;
        h30Var.getClass();
        h30.q();
        m20 m20Var = null;
        byte[] bArr = null;
        m20Var = null;
        m20Var = null;
        m20Var = null;
        m20Var = null;
        if (h30Var.G == 5 && h30Var.z != null && h30Var.r == 0 && h30Var.s == h30Var.j()) {
            h30Var.p();
            f30 f30Var = h30Var.z;
            long j = h30Var.j();
            long length = f30Var.b.length();
            h30Var.a(f30Var, length);
            synchronized (h30Var.l) {
                if (f30Var.d && !f30Var.e) {
                    f30Var.e = true;
                    h30Var.k.execute(new v20(h30Var, f30Var, length, j, (byte) 0));
                    File file = f30Var.b;
                    byte[] bArr2 = h30Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    h30Var.C = new m20(file, j, bArr);
                    h30Var.s(8);
                    h30Var.c();
                    h30Var.t();
                    h30Var.l("detached_preview");
                    m20Var = h30Var.C;
                }
            }
        }
        if (m20Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        h30 h30Var = this.b;
        h30Var.getClass();
        h30.q();
        if (h30Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        h30 h30Var = this.b;
        h30Var.getClass();
        h30.q();
        if (h30Var.G != 1) {
            return false;
        }
        File file = h30Var.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            h30Var.h.b("start requested");
            h30Var.d();
            h30Var.s(2);
            h30Var.u(0L, -1L, null);
            return true;
        }
        h30Var.g(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }
}

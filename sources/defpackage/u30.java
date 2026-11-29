package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class u30 {
    public final h40 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public u30(Context context, File file, rp6 rp6Var) {
        c40 c40Var = new c40(context, (byte) 0);
        c40Var.c = file;
        e40 e40Var = (e40) zkd.c.a();
        if (e40Var != null) {
            c40Var.d = e40Var;
            c40Var.a = false;
            c40Var.e = new si2(this, rp6Var, false, (byte) 7);
            c40Var.f = new nz6(this, rp6Var, false, (byte) 5);
            c40Var.g = new bnf((byte) 13);
            this.b = new h40(c40Var);
            return;
        }
        no5.i("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        h40 h40Var = this.b;
        h40Var.getClass();
        h40.q();
        m30 m30Var = null;
        byte[] bArr = null;
        m30Var = null;
        m30Var = null;
        m30Var = null;
        m30Var = null;
        if (h40Var.G == 5 && h40Var.z != null && h40Var.r == 0 && h40Var.s == h40Var.j()) {
            h40Var.p();
            f40 f40Var = h40Var.z;
            long j = h40Var.j();
            long length = f40Var.b.length();
            h40Var.a(f40Var, length);
            synchronized (h40Var.l) {
                if (f40Var.d && !f40Var.e) {
                    f40Var.e = true;
                    h40Var.k.execute(new v30(h40Var, f40Var, length, j, (byte) 0));
                    File file = f40Var.b;
                    byte[] bArr2 = h40Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    h40Var.C = new m30(file, j, bArr);
                    h40Var.s(8);
                    h40Var.c();
                    h40Var.t();
                    h40Var.l("detached_preview");
                    m30Var = h40Var.C;
                }
            }
        }
        if (m30Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        h40 h40Var = this.b;
        h40Var.getClass();
        h40.q();
        if (h40Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        h40 h40Var = this.b;
        h40Var.getClass();
        h40.q();
        if (h40Var.G != 1) {
            return false;
        }
        File file = h40Var.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            h40Var.h.b("start requested");
            h40Var.d();
            h40Var.s(2);
            h40Var.u(0L, -1L, null);
            return true;
        }
        h40Var.g(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }
}

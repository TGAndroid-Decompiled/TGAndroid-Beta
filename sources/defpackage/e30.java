package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class e30 {
    public final r30 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public e30(Context context, File file, xq6 xq6Var) {
        m30 m30Var = new m30(context, (byte) 0);
        m30Var.c = file;
        o30 o30Var = (o30) lnd.c.a();
        if (o30Var != null) {
            m30Var.d = o30Var;
            m30Var.a = false;
            m30Var.e = new t07(this, xq6Var, (byte) 5);
            m30Var.f = new ni2(this, xq6Var, false, (byte) 6);
            m30Var.g = new kpf((byte) 13);
            this.b = new r30(m30Var);
            return;
        }
        te6.i("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        r30 r30Var = this.b;
        r30Var.getClass();
        r30.q();
        w20 w20Var = null;
        byte[] bArr = null;
        w20Var = null;
        w20Var = null;
        w20Var = null;
        w20Var = null;
        if (r30Var.G == 5 && r30Var.z != null && r30Var.r == 0 && r30Var.s == r30Var.j()) {
            r30Var.p();
            p30 p30Var = r30Var.z;
            long j = r30Var.j();
            long length = p30Var.b.length();
            r30Var.a(p30Var, length);
            synchronized (r30Var.l) {
                if (p30Var.d && !p30Var.e) {
                    p30Var.e = true;
                    r30Var.k.execute(new f30(r30Var, p30Var, length, j, (byte) 0));
                    File file = p30Var.b;
                    byte[] bArr2 = r30Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    r30Var.C = new w20(file, j, bArr);
                    r30Var.s(8);
                    r30Var.c();
                    r30Var.t();
                    r30Var.l("detached_preview");
                    w20Var = r30Var.C;
                }
            }
        }
        if (w20Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        r30 r30Var = this.b;
        r30Var.getClass();
        r30.q();
        if (r30Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        r30 r30Var = this.b;
        r30Var.getClass();
        r30.q();
        if (r30Var.G != 1) {
            return false;
        }
        File file = r30Var.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            r30Var.h.b("start requested");
            r30Var.d();
            r30Var.s(2);
            r30Var.u(0L, -1L, null);
            return true;
        }
        r30Var.g(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }
}

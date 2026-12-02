package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class r30 {
    public final e40 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public r30(Context context, File file, rr6 rr6Var) {
        z30 z30Var = new z30(context, (byte) 0);
        z30Var.c = file;
        b40 b40Var = (b40) lod.c.a();
        if (b40Var != null) {
            z30Var.d = b40Var;
            z30Var.a = false;
            z30Var.e = new n17(this, rr6Var, (byte) 5);
            z30Var.f = new aj2(this, rr6Var, false, (byte) 6);
            z30Var.g = new kqf((byte) 13);
            this.b = new e40(z30Var);
            return;
        }
        of6.i("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        e40 e40Var = this.b;
        e40Var.getClass();
        e40.q();
        j30 j30Var = null;
        byte[] bArr = null;
        j30Var = null;
        j30Var = null;
        j30Var = null;
        j30Var = null;
        if (e40Var.G == 5 && e40Var.z != null && e40Var.r == 0 && e40Var.s == e40Var.j()) {
            e40Var.p();
            c40 c40Var = e40Var.z;
            long j = e40Var.j();
            long length = c40Var.b.length();
            e40Var.a(c40Var, length);
            synchronized (e40Var.l) {
                if (c40Var.d && !c40Var.e) {
                    c40Var.e = true;
                    e40Var.k.execute(new s30(e40Var, c40Var, length, j, (byte) 0));
                    File file = c40Var.b;
                    byte[] bArr2 = e40Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    e40Var.C = new j30(file, j, bArr);
                    e40Var.s(8);
                    e40Var.c();
                    e40Var.t();
                    e40Var.l("detached_preview");
                    j30Var = e40Var.C;
                }
            }
        }
        if (j30Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        e40 e40Var = this.b;
        e40Var.getClass();
        e40.q();
        if (e40Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        e40 e40Var = this.b;
        e40Var.getClass();
        e40.q();
        if (e40Var.G != 1) {
            return false;
        }
        File file = e40Var.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            e40Var.h.b("start requested");
            e40Var.d();
            e40Var.s(2);
            e40Var.u(0L, -1L, null);
            return true;
        }
        e40Var.g(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }
}

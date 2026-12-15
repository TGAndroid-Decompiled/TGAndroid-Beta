package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class b40 {
    public final q40 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public b40(Context context, File file, fu6 fu6Var) {
        k40 k40Var = new k40(context, (byte) 0);
        k40Var.c = file;
        m40 m40Var = (m40) wsd.a.a();
        if (m40Var != null) {
            k40Var.d = m40Var;
            k40Var.a = false;
            k40Var.e = new x37(this, fu6Var, (byte) 5);
            k40Var.f = new vj2(this, fu6Var, false, (byte) 6);
            k40Var.g = new wuf((byte) 13);
            this.b = new q40(k40Var);
            return;
        }
        ji6.j("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        q40 q40Var = this.b;
        q40Var.getClass();
        q40.s();
        t30 t30Var = null;
        byte[] bArr = null;
        t30Var = null;
        t30Var = null;
        t30Var = null;
        t30Var = null;
        if (q40Var.G == 5 && q40Var.z != null && q40Var.r == 0 && q40Var.s == q40Var.k()) {
            q40Var.r();
            n40 n40Var = q40Var.z;
            long k = q40Var.k();
            long length = n40Var.b.length();
            q40Var.a(n40Var, length);
            synchronized (q40Var.l) {
                if (n40Var.d && !n40Var.e) {
                    n40Var.e = true;
                    q40Var.k.execute(new f40(q40Var, n40Var, length, k, (byte) 2));
                    File file = n40Var.b;
                    byte[] bArr2 = q40Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    q40Var.C = new t30(file, k, bArr);
                    q40Var.u(8);
                    q40Var.c();
                    q40Var.v();
                    q40Var.m("detached_preview");
                    t30Var = q40Var.C;
                }
            }
        }
        if (t30Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        q40 q40Var = this.b;
        q40Var.getClass();
        q40.s();
        if (q40Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c(long j, File file) {
        q40 q40Var = this.b;
        q40Var.getClass();
        q40.s();
        if (q40Var.G != 1 || j <= 0 || !file.isFile() || !q40Var.g()) {
            return false;
        }
        x30 x30Var = q40Var.h;
        x30Var.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (q40Var.m) {
            q40Var.m.add(file);
        }
        long j2 = q40Var.t;
        q40Var.t = 1 + j2;
        n40 n40Var = new n40(j2, file);
        n40Var.c = file.length();
        synchronized (q40Var.l) {
            q40Var.z = n40Var;
            q40Var.k.execute(new c40(q40Var, n40Var, file, (byte) 0));
        }
        long j3 = (j * 48000) / 1000;
        q40Var.p = j3;
        q40Var.r = 0L;
        q40Var.s = q40.t(j3);
        q40Var.u(4);
        q40Var.p();
        return true;
    }
}

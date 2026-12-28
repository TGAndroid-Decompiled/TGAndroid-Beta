package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class v40 {
    public final j50 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public v40(Context context, File file, gu6 gu6Var) {
        d50 d50Var = new d50(context, (byte) 0);
        d50Var.c = file;
        f50 f50Var = (f50) kfg.a.a();
        if (f50Var != null) {
            d50Var.d = f50Var;
            d50Var.a = false;
            d50Var.e = new fj2(this, gu6Var, false, (byte) 7);
            d50Var.f = new v37(this, gu6Var, false, (byte) 5);
            d50Var.g = new dm5((byte) 14);
            this.b = new j50(d50Var);
            return;
        }
        ji6.l("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        j50 j50Var = this.b;
        j50Var.getClass();
        j50.s();
        n40 n40Var = null;
        byte[] bArr = null;
        n40Var = null;
        n40Var = null;
        n40Var = null;
        n40Var = null;
        if (j50Var.G == 5 && j50Var.z != null && j50Var.r == 0 && j50Var.s == j50Var.k()) {
            j50Var.r();
            g50 g50Var = j50Var.z;
            long k = j50Var.k();
            long length = g50Var.b.length();
            j50Var.a(g50Var, length);
            synchronized (j50Var.l) {
                if (g50Var.d && !g50Var.e) {
                    g50Var.e = true;
                    j50Var.k.execute(new y40(j50Var, g50Var, length, k, (byte) 2));
                    File file = g50Var.b;
                    byte[] bArr2 = j50Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    j50Var.C = new n40(file, k, bArr);
                    j50Var.u(8);
                    j50Var.c();
                    j50Var.v();
                    j50Var.m("detached_preview");
                    n40Var = j50Var.C;
                }
            }
        }
        if (n40Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        j50 j50Var = this.b;
        j50Var.getClass();
        j50.s();
        if (j50Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c(long j, File file) {
        j50 j50Var = this.b;
        j50Var.getClass();
        j50.s();
        if (j50Var.G != 1 || j <= 0 || !file.isFile() || !j50Var.g()) {
            return false;
        }
        r40 r40Var = j50Var.h;
        r40Var.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (j50Var.m) {
            j50Var.m.add(file);
        }
        long j2 = j50Var.t;
        j50Var.t = 1 + j2;
        g50 g50Var = new g50(j2, file);
        g50Var.c = file.length();
        synchronized (j50Var.l) {
            j50Var.z = g50Var;
            j50Var.k.execute(new w40(j50Var, g50Var, file, (byte) 0));
        }
        long j3 = (j * 48000) / 1000;
        j50Var.p = j3;
        j50Var.r = 0L;
        j50Var.s = j50.t(j3);
        j50Var.u(4);
        j50Var.p();
        return true;
    }
}

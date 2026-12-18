package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class l40 {
    public final a50 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public l40(Context context, File file, a07 a07Var) {
        u40 u40Var = new u40(context, (byte) 0);
        u40Var.c = file;
        w40 w40Var = (w40) d3e.a.a();
        if (w40Var != null) {
            u40Var.d = w40Var;
            u40Var.a = false;
            u40Var.e = new o97(this, a07Var);
            u40Var.f = new yk2(this, a07Var, false, (byte) 6);
            u40Var.g = new Object();
            this.b = new a50(u40Var);
            return;
        }
        nn6.k("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        a50 a50Var = this.b;
        a50Var.getClass();
        a50.s();
        d40 d40Var = null;
        byte[] bArr = null;
        d40Var = null;
        d40Var = null;
        d40Var = null;
        d40Var = null;
        if (a50Var.G == 5 && a50Var.z != null && a50Var.r == 0 && a50Var.s == a50Var.k()) {
            a50Var.r();
            x40 x40Var = a50Var.z;
            long k = a50Var.k();
            long length = x40Var.b.length();
            a50Var.a(x40Var, length);
            synchronized (a50Var.l) {
                if (x40Var.d && !x40Var.e) {
                    x40Var.e = true;
                    a50Var.k.execute(new p40(a50Var, x40Var, length, k, (byte) 2));
                    File file = x40Var.b;
                    byte[] bArr2 = a50Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    a50Var.C = new d40(file, k, bArr);
                    a50Var.u(8);
                    a50Var.c();
                    a50Var.v();
                    a50Var.m("detached_preview");
                    d40Var = a50Var.C;
                }
            }
        }
        if (d40Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        a50 a50Var = this.b;
        a50Var.getClass();
        a50.s();
        if (a50Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c(long j, File file) {
        a50 a50Var = this.b;
        a50Var.getClass();
        a50.s();
        if (a50Var.G != 1 || j <= 0 || !file.isFile() || !a50Var.g()) {
            return false;
        }
        h40 h40Var = a50Var.h;
        h40Var.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (a50Var.m) {
            a50Var.m.add(file);
        }
        long j2 = a50Var.t;
        a50Var.t = 1 + j2;
        x40 x40Var = new x40(j2, file);
        x40Var.c = file.length();
        synchronized (a50Var.l) {
            a50Var.z = x40Var;
            a50Var.k.execute(new m40(a50Var, x40Var, file, (byte) 0));
        }
        long j3 = (j * 48000) / 1000;
        a50Var.p = j3;
        a50Var.r = 0L;
        a50Var.s = a50.t(j3);
        a50Var.u(4);
        a50Var.p();
        return true;
    }
}

package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class m50 {
    public final a60 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public m50(Context context, File file, w07 w07Var) {
        u50 u50Var = new u50(context, (byte) 0);
        u50Var.c = file;
        w50 w50Var = (w50) n4e.a.a();
        if (w50Var != null) {
            u50Var.d = w50Var;
            u50Var.a = false;
            u50Var.e = new zl2(this, w07Var, (byte) 6);
            u50Var.f = new la7(this, w07Var, false, (byte) 5);
            u50Var.g = new Object();
            this.b = new a60(u50Var);
            return;
        }
        to6.k("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        a60 a60Var = this.b;
        a60Var.getClass();
        a60.s();
        e50 e50Var = null;
        byte[] bArr = null;
        e50Var = null;
        e50Var = null;
        e50Var = null;
        e50Var = null;
        if (a60Var.G == 5 && a60Var.z != null && a60Var.r == 0 && a60Var.s == a60Var.k()) {
            a60Var.r();
            x50 x50Var = a60Var.z;
            long k = a60Var.k();
            long length = x50Var.b.length();
            a60Var.a(x50Var, length);
            synchronized (a60Var.l) {
                if (x50Var.d && !x50Var.e) {
                    x50Var.e = true;
                    a60Var.k.execute(new p50(a60Var, x50Var, length, k, (byte) 2));
                    File file = x50Var.b;
                    byte[] bArr2 = a60Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    a60Var.C = new e50(file, k, bArr);
                    a60Var.u(8);
                    a60Var.c();
                    a60Var.v();
                    a60Var.m("detached_preview");
                    e50Var = a60Var.C;
                }
            }
        }
        if (e50Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        a60 a60Var = this.b;
        a60Var.getClass();
        a60.s();
        if (a60Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c(long j, File file) {
        a60 a60Var = this.b;
        a60Var.getClass();
        a60.s();
        if (a60Var.G != 1 || j <= 0 || !file.isFile() || !a60Var.g()) {
            return false;
        }
        i50 i50Var = a60Var.h;
        i50Var.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (a60Var.m) {
            a60Var.m.add(file);
        }
        long j2 = a60Var.t;
        a60Var.t = 1 + j2;
        x50 x50Var = new x50(j2, file);
        x50Var.c = file.length();
        synchronized (a60Var.l) {
            a60Var.z = x50Var;
            a60Var.k.execute(new n50(a60Var, x50Var, file, (byte) 0));
        }
        long j3 = (j * 48000) / 1000;
        a60Var.p = j3;
        a60Var.r = 0L;
        a60Var.s = a60.t(j3);
        a60Var.u(4);
        a60Var.p();
        return true;
    }
}

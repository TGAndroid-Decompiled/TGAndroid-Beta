package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
public final class q40 {
    public final e50 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public q40(Context context, File file, pr6 pr6Var) {
        y40 y40Var = new y40(context, (byte) 0);
        y40Var.c = file;
        a50 a50Var = (a50) vqg.a.a();
        if (a50Var != null) {
            y40Var.d = a50Var;
            y40Var.a = false;
            y40Var.e = new uh2(this, pr6Var, (byte) 6);
            y40Var.f = new e17(this, pr6Var, false, (byte) 5);
            y40Var.g = new bj5((byte) 14);
            this.b = new e50(y40Var);
            return;
        }
        qf6.j("Noise suppression mode is required");
        throw null;
    }

    public final boolean a() {
        e50 e50Var = this.b;
        e50Var.getClass();
        e50.s();
        i40 i40Var = null;
        byte[] bArr = null;
        i40Var = null;
        i40Var = null;
        i40Var = null;
        i40Var = null;
        if (e50Var.G == 5 && e50Var.z != null && e50Var.r == 0 && e50Var.s == e50Var.k()) {
            e50Var.r();
            b50 b50Var = e50Var.z;
            long k = e50Var.k();
            long length = b50Var.b.length();
            e50Var.a(b50Var, length);
            synchronized (e50Var.l) {
                if (b50Var.d && !b50Var.e) {
                    b50Var.e = true;
                    e50Var.k.execute(new t40(e50Var, b50Var, length, k, (byte) 2));
                    File file = b50Var.b;
                    byte[] bArr2 = e50Var.B;
                    if (bArr2 != null) {
                        bArr = (byte[]) bArr2.clone();
                    }
                    e50Var.C = new i40(file, k, bArr);
                    e50Var.u(8);
                    e50Var.c();
                    e50Var.v();
                    e50Var.m("detached_preview");
                    i40Var = e50Var.C;
                }
            }
        }
        if (i40Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        e50 e50Var = this.b;
        e50Var.getClass();
        e50.s();
        if (e50Var.e().a == 5) {
            return true;
        }
        return false;
    }

    public final boolean c(long j, File file) {
        e50 e50Var = this.b;
        e50Var.getClass();
        e50.s();
        if (e50Var.G != 1 || j <= 0 || !file.isFile() || !e50Var.g()) {
            return false;
        }
        m40 m40Var = e50Var.h;
        m40Var.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (e50Var.m) {
            e50Var.m.add(file);
        }
        long j2 = e50Var.t;
        e50Var.t = 1 + j2;
        b50 b50Var = new b50(j2, file);
        b50Var.c = file.length();
        synchronized (e50Var.l) {
            e50Var.z = b50Var;
            e50Var.k.execute(new r40(e50Var, b50Var, file, (byte) 0));
        }
        long j3 = (j * 48000) / 1000;
        e50Var.p = j3;
        e50Var.r = 0L;
        e50Var.s = e50.t(j3);
        e50Var.u(4);
        e50Var.p();
        return true;
    }
}

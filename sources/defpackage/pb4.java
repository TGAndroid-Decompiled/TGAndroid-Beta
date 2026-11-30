package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
public final class pb4 {
    public final ab4 a;
    public jb4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public pb4(js3 js3Var, ab4 ab4Var) {
        this.a = ab4Var;
    }

    public final void a(jb4 jb4Var, boolean z, boolean z2) {
        boolean z3;
        b();
        this.b = jb4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        if (z && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.e = z3;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        Integer num;
        jb4 jb4Var = this.b;
        if (jb4Var != null) {
            this.b = null;
            if (this.e) {
                num = Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c));
            } else {
                num = null;
            }
            String str = this.a.b;
            if (jb4Var == gb4.h) {
                gb4.h = null;
            }
            jb4Var.i = num;
            if (str != null) {
                gb4.e.postRunnable(new za4(str, jb4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4;
        boolean z5 = false;
        if (this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000) {
            z4 = true;
        } else {
            z4 = false;
        }
        jb4 jb4Var = this.b;
        if (jb4Var != null && (!z || z4)) {
            this.e = true;
        }
        if (jb4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z5 = true;
        }
        if (jb4Var != null && this.e && (z4 || (!this.d ? !((!z2 || this.f) && !z5) : !z3))) {
            b();
        }
        this.f = z2;
    }

    public final void d(long j) {
        if (this.b != null) {
            if ((!this.d || !this.e) && j >= this.c + 1000) {
                b();
            }
        }
    }
}

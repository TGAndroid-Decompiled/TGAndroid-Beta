package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
public final class ke4 {
    public final vd4 a;
    public ee4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public ke4(tu3 tu3Var, vd4 vd4Var) {
        this.a = vd4Var;
    }

    public final void a(ee4 ee4Var, boolean z, boolean z2) {
        boolean z3;
        b();
        this.b = ee4Var;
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
        ee4 ee4Var = this.b;
        if (ee4Var != null) {
            this.b = null;
            if (this.e) {
                num = Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c));
            } else {
                num = null;
            }
            String str = this.a.b;
            if (ee4Var == be4.h) {
                be4.h = null;
            }
            ee4Var.i = num;
            if (str != null) {
                be4.e.postRunnable(new ud4(str, ee4Var, (byte) 0));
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
        ee4 ee4Var = this.b;
        if (ee4Var != null && (!z || z4)) {
            this.e = true;
        }
        if (ee4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z5 = true;
        }
        if (ee4Var != null && this.e && (z4 || (!this.d ? !((!z2 || this.f) && !z5) : !z3))) {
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

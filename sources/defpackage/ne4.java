package defpackage;

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
public final class ne4 {
    public final yd4 a;
    public he4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public ne4(wu3 wu3Var, yd4 yd4Var) {
        this.a = yd4Var;
    }

    public final void a(he4 he4Var, boolean z, boolean z2) {
        boolean z3;
        b();
        this.b = he4Var;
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
        he4 he4Var = this.b;
        if (he4Var != null) {
            this.b = null;
            if (this.e) {
                num = Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c));
            } else {
                num = null;
            }
            String str = this.a.b;
            if (he4Var == ee4.h) {
                ee4.h = null;
            }
            he4Var.i = num;
            if (str != null) {
                ee4.e.postRunnable(new xd4(str, he4Var, (byte) 0));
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
        he4 he4Var = this.b;
        if (he4Var != null && (!z || z4)) {
            this.e = true;
        }
        if (he4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z5 = true;
        }
        if (he4Var != null && this.e && (z4 || (!this.d ? !((!z2 || this.f) && !z5) : !z3))) {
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

package defpackage;

import android.text.TextUtils;
public final class bm4 extends la {
    public CharSequence c;
    public ni7 d;
    public ayb e;

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bm4)) {
            return false;
        }
        bm4 bm4Var = (bm4) obj;
        int i = bm4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, bm4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            ni7 ni7Var = this.d;
            if (ni7Var == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ni7 ni7Var2 = bm4Var.d;
            if (ni7Var2 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 != z4) {
                return false;
            }
            if (ni7Var != null && ni7Var.a != ni7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            ayb aybVar = this.e;
            if (aybVar == null) {
                z = true;
            } else {
                z = false;
            }
            ayb aybVar2 = bm4Var.e;
            if (aybVar2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                return false;
            }
            if (aybVar != null && aybVar.filter.id != aybVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}

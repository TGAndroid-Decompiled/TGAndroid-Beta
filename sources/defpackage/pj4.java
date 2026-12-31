package defpackage;

import android.text.TextUtils;
public final class pj4 extends na {
    public CharSequence c;
    public mf7 d;
    public sub e;

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pj4)) {
            return false;
        }
        pj4 pj4Var = (pj4) obj;
        int i = pj4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, pj4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            mf7 mf7Var = this.d;
            if (mf7Var == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            mf7 mf7Var2 = pj4Var.d;
            if (mf7Var2 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 != z4) {
                return false;
            }
            if (mf7Var != null && mf7Var.a != mf7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            sub subVar = this.e;
            if (subVar == null) {
                z = true;
            } else {
                z = false;
            }
            sub subVar2 = pj4Var.e;
            if (subVar2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                return false;
            }
            if (subVar != null && subVar.filter.id != subVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}

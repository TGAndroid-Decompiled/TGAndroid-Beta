package defpackage;

import android.text.TextUtils;
public final class vp4 extends na {
    public CharSequence c;
    public qp7 d;
    public n2c e;

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vp4)) {
            return false;
        }
        vp4 vp4Var = (vp4) obj;
        int i = vp4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, vp4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            qp7 qp7Var = this.d;
            if (qp7Var == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            qp7 qp7Var2 = vp4Var.d;
            if (qp7Var2 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 != z4) {
                return false;
            }
            if (qp7Var != null && qp7Var.a != qp7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            n2c n2cVar = this.e;
            if (n2cVar == null) {
                z = true;
            } else {
                z = false;
            }
            n2c n2cVar2 = vp4Var.e;
            if (n2cVar2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                return false;
            }
            if (n2cVar != null && n2cVar.filter.id != n2cVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}

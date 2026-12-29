package defpackage;

import android.text.TextUtils;
public final class cm4 extends la {
    public CharSequence c;
    public sj7 d;
    public i0c e;

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cm4)) {
            return false;
        }
        cm4 cm4Var = (cm4) obj;
        int i = cm4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, cm4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            sj7 sj7Var = this.d;
            if (sj7Var == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            sj7 sj7Var2 = cm4Var.d;
            if (sj7Var2 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 != z4) {
                return false;
            }
            if (sj7Var != null && sj7Var.a != sj7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            i0c i0cVar = this.e;
            if (i0cVar == null) {
                z = true;
            } else {
                z = false;
            }
            i0c i0cVar2 = cm4Var.e;
            if (i0cVar2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                return false;
            }
            if (i0cVar != null && i0cVar.filter.id != i0cVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}

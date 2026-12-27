package defpackage;

import android.view.View;
public final class py9 implements Runnable {
    public final byte a;
    public final uz9 b;
    public final jn0 c;

    public py9(uz9 uz9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = jn0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        jn0 jn0Var = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                uz9Var.i3(jn0Var);
                return;
            case 1:
                View L1 = uz9Var.L1(jn0Var);
                if (L1 instanceof p3a) {
                    p3a p3aVar = (p3a) L1;
                    p3aVar.A();
                    p3aVar.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                uz9Var.i3(jn0Var);
                return;
            case 3:
                uz9Var.h3(jn0Var, true);
                return;
            case 4:
                uz9Var.h3(jn0Var, false);
                return;
            case 5:
                uz9Var.h3(jn0Var, true);
                return;
            case 6:
                uz9Var.i3(jn0Var);
                return;
            case 7:
                uz9Var.g3(jn0Var, false);
                return;
            case 8:
                uz9Var.g3(jn0Var, true);
                return;
            case 9:
                uz9Var.g3(jn0Var, true);
                return;
            case 10:
                uz9Var.i3(jn0Var);
                return;
            case 11:
                uz9Var.h3(jn0Var, false);
                return;
            case 12:
                uz9Var.g3(jn0Var, true);
                return;
            case 13:
                View L12 = uz9Var.L1(jn0Var);
                if (L12 instanceof ppd) {
                    uz9Var.y3.a0(0, 0, (ppd) L12);
                    return;
                }
                return;
            case 14:
                View L13 = uz9Var.L1(jn0Var);
                if (L13 instanceof ppd) {
                    if (L13 instanceof p3a) {
                        i = ((p3a) L13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    uz9Var.y3.a0(0, i, (ppd) L13);
                    return;
                }
                return;
            case 15:
                uz9Var.k3(jn0Var);
                return;
            case 16:
                uz9Var.i3(jn0Var);
                return;
            case 17:
                View L14 = uz9Var.L1(jn0Var);
                if (L14 instanceof p3a) {
                    p3a p3aVar2 = (p3a) L14;
                    p3aVar2.A();
                    p3aVar2.getEditText().setSelection(p3aVar2.getEditText().length());
                    return;
                } else if (L14 instanceof c3a) {
                    c3a c3aVar = (c3a) L14;
                    if (c3aVar.getGrid().getChildCount() > 0) {
                        View childAt = c3aVar.getGrid().getChildAt(0);
                        if (childAt instanceof f3a) {
                            ((f3a) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                uz9Var.j3(jn0Var);
                return;
            case 19:
                View L15 = uz9Var.L1(jn0Var);
                if (L15 instanceof ww9) {
                    ((ww9) L15).d.P();
                    return;
                }
                return;
            case 20:
                uz9Var.j3(jn0Var);
                return;
            case 21:
                View L16 = uz9Var.L1(jn0Var);
                if (L16 instanceof p3a) {
                    p3a p3aVar3 = (p3a) L16;
                    p3aVar3.A();
                    p3aVar3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                uz9Var.m5(jn0Var, "");
                return;
            case 23:
                uz9Var.j3(jn0Var);
                return;
            case 24:
                View L17 = uz9Var.L1(jn0Var);
                if (L17 instanceof p3a) {
                    p3a p3aVar4 = (p3a) L17;
                    p3aVar4.A();
                    p3aVar4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                uz9Var.i3(jn0Var);
                return;
            case 26:
                uz9Var.i3(jn0Var);
                return;
            case 27:
                uz9Var.i3(jn0Var);
                return;
            case 28:
                uz9Var.i3(jn0Var);
                return;
            default:
                uz9Var.i3(jn0Var);
                return;
        }
    }
}

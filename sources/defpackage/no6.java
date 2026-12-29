package defpackage;

import android.content.Context;
public final class no6 extends lm6 {
    public final byte e;
    public final axa f;

    public no6(po6 po6Var, Context context, byte b) {
        super(po6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = po6Var;
                super(po6Var.y0, context);
                return;
            default:
                this.f = po6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        axa axaVar = this.f;
        switch (b) {
            case 0:
                return ((po6) axaVar).o0;
            case 1:
                return ((po6) axaVar).o0;
            default:
                return ((mn6) axaVar).Q;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        axa axaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                po6 po6Var = (po6) axaVar;
                if (po6Var.e0 > 0 && po6Var.a0 != null) {
                    return false;
                }
                return true;
            case 1:
                po6 po6Var2 = (po6) axaVar;
                if (!isClickable() || getVisibility() != 0 || po6Var2.j0) {
                    return false;
                }
                no6 no6Var = po6Var2.w;
                if ((no6Var != null && no6Var.getVisibility() != 8) || po6Var2.o0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                mn6 mn6Var = (mn6) axaVar;
                if (mn6Var.T > 0 && mn6Var.R != null) {
                    return false;
                }
                return true;
        }
    }

    public no6(mn6 mn6Var, Context context) {
        super(mn6Var.e0, context);
        this.e = (byte) 2;
        this.f = mn6Var;
    }
}

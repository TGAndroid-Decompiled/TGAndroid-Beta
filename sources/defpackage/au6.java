package defpackage;

import android.content.Context;
public final class au6 extends xr6 {
    public final byte e;
    public final h6b f;

    public au6(cu6 cu6Var, Context context, byte b) {
        super(cu6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = cu6Var;
                super(cu6Var.y0, context);
                return;
            default:
                this.f = cu6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        h6b h6bVar = this.f;
        switch (b) {
            case 0:
                return ((cu6) h6bVar).o0;
            case 1:
                return ((cu6) h6bVar).o0;
            default:
                return ((ys6) h6bVar).Q;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        h6b h6bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                cu6 cu6Var = (cu6) h6bVar;
                if (cu6Var.e0 > 0 && cu6Var.a0 != null) {
                    return false;
                }
                return true;
            case 1:
                cu6 cu6Var2 = (cu6) h6bVar;
                if (!isClickable() || getVisibility() != 0 || cu6Var2.j0) {
                    return false;
                }
                au6 au6Var = cu6Var2.w;
                if ((au6Var != null && au6Var.getVisibility() != 8) || cu6Var2.o0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                ys6 ys6Var = (ys6) h6bVar;
                if (ys6Var.T > 0 && ys6Var.R != null) {
                    return false;
                }
                return true;
        }
    }

    public au6(ys6 ys6Var, Context context) {
        super(ys6Var.e0, context);
        this.e = (byte) 2;
        this.f = ys6Var;
    }
}

package defpackage;

import android.content.Context;
public final class si6 extends tg6 {
    public final byte e;
    public final ypa f;

    public si6(vi6 vi6Var, Context context, byte b) {
        super(vi6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = vi6Var;
                super(vi6Var.v0, context);
                return;
            default:
                this.f = vi6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        ypa ypaVar = this.f;
        switch (b) {
            case 0:
                return ((vi6) ypaVar).l0;
            case 1:
                return ((vi6) ypaVar).l0;
            default:
                return ((th6) ypaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        ypa ypaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                vi6 vi6Var = (vi6) ypaVar;
                if (vi6Var.b0 > 0 && vi6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                vi6 vi6Var2 = (vi6) ypaVar;
                if (!isClickable() || getVisibility() != 0 || vi6Var2.g0) {
                    return false;
                }
                si6 si6Var = vi6Var2.w;
                if ((si6Var != null && si6Var.getVisibility() != 8) || vi6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                th6 th6Var = (th6) ypaVar;
                if (th6Var.Q > 0 && th6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public si6(th6 th6Var, Context context) {
        super(th6Var.b0, context);
        this.e = (byte) 2;
        this.f = th6Var;
    }
}

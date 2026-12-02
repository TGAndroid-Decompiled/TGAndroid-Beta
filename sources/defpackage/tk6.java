package defpackage;

import android.content.Context;
public final class tk6 extends vi6 {
    public final byte e;
    public final vsa f;

    public tk6(vk6 vk6Var, Context context, byte b) {
        super(vk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = vk6Var;
                super(vk6Var.v0, context);
                return;
            default:
                this.f = vk6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                return ((vk6) vsaVar).l0;
            case 1:
                return ((vk6) vsaVar).l0;
            default:
                return ((uj6) vsaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                vk6 vk6Var = (vk6) vsaVar;
                if (vk6Var.b0 > 0 && vk6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                vk6 vk6Var2 = (vk6) vsaVar;
                if (!isClickable() || getVisibility() != 0 || vk6Var2.g0) {
                    return false;
                }
                tk6 tk6Var = vk6Var2.w;
                if ((tk6Var != null && tk6Var.getVisibility() != 8) || vk6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                uj6 uj6Var = (uj6) vsaVar;
                if (uj6Var.Q > 0 && uj6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public tk6(uj6 uj6Var, Context context) {
        super(uj6Var.b0, context);
        this.e = (byte) 2;
        this.f = uj6Var;
    }
}

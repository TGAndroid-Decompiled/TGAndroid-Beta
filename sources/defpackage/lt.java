package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lt extends xb6 {
    public final byte I;

    public lt(kh1 kh1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(zh9 zh9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return nm.M(4000.0f);
            default:
                return super.V0(zh9Var);
        }
    }

    @Override
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        switch (this.I) {
            case 2:
                zb6 zb6Var = new zb6(recyclerView.getContext(), 0);
                zb6Var.a = i;
                v0(zb6Var);
                return;
            case 11:
                tl8 tl8Var = new tl8(recyclerView.getContext());
                tl8Var.a = i;
                v0(tl8Var);
                return;
            default:
                super.u0(recyclerView, zh9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.I) {
            case 0:
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 13:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
                return false;
            case 1:
            case 4:
            case 7:
            case 11:
            case 12:
            default:
                return super.x0();
            case 2:
            case 15:
            case 16:
                return true;
        }
    }

    public lt(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public lt(byte b) {
        this.I = b;
    }
}

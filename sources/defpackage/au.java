package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class au extends bi6 {
    public final byte I;

    public au(yi1 yi1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(so9 so9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return cn.M(4000.0f);
            default:
                return super.V0(so9Var);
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
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.I) {
            case 2:
                di6 di6Var = new di6(recyclerView.getContext(), 0);
                di6Var.a = i;
                v0(di6Var);
                return;
            case 11:
                pr8 pr8Var = new pr8(recyclerView.getContext());
                pr8Var.a = i;
                v0(pr8Var);
                return;
            default:
                super.u0(recyclerView, so9Var, i);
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

    public au(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public au(byte b) {
        this.I = b;
    }
}

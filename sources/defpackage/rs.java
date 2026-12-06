package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class rs extends l96 {
    public final byte I;

    public rs(dh1 dh1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(bf9 bf9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return ul.M(4000.0f);
            default:
                return super.V0(bf9Var);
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
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.I) {
            case 2:
                n96 n96Var = new n96(recyclerView.getContext(), 0);
                n96Var.a = i;
                v0(n96Var);
                return;
            case 11:
                ii8 ii8Var = new ii8(recyclerView.getContext());
                ii8Var.a = i;
                v0(ii8Var);
                return;
            default:
                super.u0(recyclerView, bf9Var, i);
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

    public rs(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public rs(byte b) {
        this.I = b;
    }
}

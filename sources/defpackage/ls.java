package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ls extends v86 {
    public final byte I;

    public ls(xg1 xg1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(md9 md9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return ol.M(4000.0f);
            default:
                return super.V0(md9Var);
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
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.I) {
            case 2:
                x86 x86Var = new x86(recyclerView.getContext(), 0);
                x86Var.a = i;
                v0(x86Var);
                return;
            case 11:
                ug8 ug8Var = new ug8(recyclerView.getContext());
                ug8Var.a = i;
                v0(ug8Var);
                return;
            default:
                super.u0(recyclerView, md9Var, i);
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

    public ls(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public ls(byte b) {
        this.I = b;
    }
}

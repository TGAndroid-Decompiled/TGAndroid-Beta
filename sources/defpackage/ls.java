package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ls extends u86 {
    public final byte I;

    public ls(xg1 xg1Var) {
        this.I = (byte) 2;
    }

    @Override
    public final int V0(ld9 ld9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return ol.M(4000.0f);
            default:
                return super.V0(ld9Var);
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
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        switch (this.I) {
            case 2:
                w86 w86Var = new w86(recyclerView.getContext(), 0);
                w86Var.a = i;
                v0(w86Var);
                return;
            case 11:
                tg8 tg8Var = new tg8(recyclerView.getContext());
                tg8Var.a = i;
                v0(tg8Var);
                return;
            default:
                super.u0(recyclerView, ld9Var, i);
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

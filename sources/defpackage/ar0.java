package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class ar0 extends r65 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public ar0(i7b i7bVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = i7bVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((i7b) this.R).Q1 != null && sc6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        switch (this.Q) {
            case 3:
                super.a0(wh2Var, ka9Var);
                tu4 tu4Var = (tu4) this.R;
                if (tu4Var.V) {
                    tu4Var.V = false;
                    tu4Var.a();
                    return;
                }
                return;
            default:
                super.a0(wh2Var, ka9Var);
                return;
        }
    }

    @Override
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        switch (this.Q) {
            case 0:
                if (((gr0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, wh2Var, ka9Var);
            default:
                return super.n0(i, wh2Var, ka9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        switch (this.Q) {
            case 1:
                p22 p22Var = new p22(this, recyclerView.getContext());
                p22Var.a = i;
                v0(p22Var);
                return;
            case 2:
                u52 u52Var = new u52(this, recyclerView.getContext());
                u52Var.a = i;
                v0(u52Var);
                return;
            default:
                super.u0(recyclerView, ka9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
            case 2:
                return false;
            default:
                return super.x0();
        }
    }

    public ar0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public ar0(k12 k12Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = k12Var;
    }
}

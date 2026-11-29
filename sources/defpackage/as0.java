package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class as0 extends m75 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public as0(p7b p7bVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = p7bVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((p7b) this.R).Q1 != null && nd6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        switch (this.Q) {
            case 3:
                super.a0(vi2Var, ua9Var);
                cv4 cv4Var = (cv4) this.R;
                if (cv4Var.V) {
                    cv4Var.V = false;
                    cv4Var.a();
                    return;
                }
                return;
            default:
                super.a0(vi2Var, ua9Var);
                return;
        }
    }

    @Override
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        switch (this.Q) {
            case 0:
                if (((gs0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, vi2Var, ua9Var);
            default:
                return super.n0(i, vi2Var, ua9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.Q) {
            case 1:
                l32 l32Var = new l32(this, recyclerView.getContext());
                l32Var.a = i;
                v0(l32Var);
                return;
            case 2:
                q62 q62Var = new q62(this, recyclerView.getContext());
                q62Var.a = i;
                v0(q62Var);
                return;
            default:
                super.u0(recyclerView, ua9Var, i);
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

    public as0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public as0(g22 g22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = g22Var;
    }
}

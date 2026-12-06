package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ds0 extends ba5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public ds0(icb icbVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = icbVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((icb) this.R).M1 != null && fg6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        switch (this.Q) {
            case 3:
                super.a0(ij2Var, bf9Var);
                hx4 hx4Var = (hx4) this.R;
                if (hx4Var.V) {
                    hx4Var.V = false;
                    hx4Var.a();
                    return;
                }
                return;
            default:
                super.a0(ij2Var, bf9Var);
                return;
        }
    }

    @Override
    public final boolean e() {
        switch (this.Q) {
            case 2:
                if (!((ChatAttachAlertPhotoLayout) this.R).b1 && super.e()) {
                    return true;
                }
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        switch (this.Q) {
            case 0:
                if (((js0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, ij2Var, bf9Var);
            default:
                return super.n0(i, ij2Var, bf9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.Q) {
            case 1:
                x32 x32Var = new x32(this, recyclerView.getContext());
                x32Var.a = i;
                v0(x32Var);
                return;
            case 2:
                e72 e72Var = new e72(this, recyclerView.getContext());
                e72Var.a = i;
                v0(e72Var);
                return;
            default:
                super.u0(recyclerView, bf9Var, i);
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

    public ds0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public ds0(p22 p22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = p22Var;
    }
}

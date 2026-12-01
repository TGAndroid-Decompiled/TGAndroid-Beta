package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class lr0 extends s85 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public lr0(t9b t9bVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = t9bVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((t9b) this.R).M1 != null && ve6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(qi2 qi2Var, vc9 vc9Var) {
        switch (this.Q) {
            case 3:
                super.a0(qi2Var, vc9Var);
                zv4 zv4Var = (zv4) this.R;
                if (zv4Var.V) {
                    zv4Var.V = false;
                    zv4Var.a();
                    return;
                }
                return;
            default:
                super.a0(qi2Var, vc9Var);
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
    public final int n0(int i, qi2 qi2Var, vc9 vc9Var) {
        switch (this.Q) {
            case 0:
                if (((rr0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, qi2Var, vc9Var);
            default:
                return super.n0(i, qi2Var, vc9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        switch (this.Q) {
            case 1:
                f32 f32Var = new f32(this, recyclerView.getContext());
                f32Var.a = i;
                v0(f32Var);
                return;
            case 2:
                m62 m62Var = new m62(this, recyclerView.getContext());
                m62Var.a = i;
                v0(m62Var);
                return;
            default:
                super.u0(recyclerView, vc9Var, i);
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

    public lr0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public lr0(x12 x12Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = x12Var;
    }
}

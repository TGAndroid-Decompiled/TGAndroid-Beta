package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class is0 extends gb5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public is0(fdb fdbVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = fdbVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((fdb) this.R).M1 != null && kh6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(mj2 mj2Var, fg9 fg9Var) {
        switch (this.Q) {
            case 3:
                super.a0(mj2Var, fg9Var);
                mx4 mx4Var = (mx4) this.R;
                if (mx4Var.V) {
                    mx4Var.V = false;
                    mx4Var.a();
                    return;
                }
                return;
            default:
                super.a0(mj2Var, fg9Var);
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
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        switch (this.Q) {
            case 0:
                if (((os0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, mj2Var, fg9Var);
            default:
                return super.n0(i, mj2Var, fg9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.Q) {
            case 1:
                b42 b42Var = new b42(this, recyclerView.getContext());
                b42Var.a = i;
                v0(b42Var);
                return;
            case 2:
                i72 i72Var = new i72(this, recyclerView.getContext());
                i72Var.a = i;
                v0(i72Var);
                return;
            default:
                super.u0(recyclerView, fg9Var, i);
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

    public is0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public is0(t22 t22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = t22Var;
    }
}

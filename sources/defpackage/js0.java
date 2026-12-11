package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class js0 extends gb5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public js0(adb adbVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = adbVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((adb) this.R).M1 != null && jh6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        switch (this.Q) {
            case 3:
                super.a0(mj2Var, wf9Var);
                kx4 kx4Var = (kx4) this.R;
                if (kx4Var.V) {
                    kx4Var.V = false;
                    kx4Var.a();
                    return;
                }
                return;
            default:
                super.a0(mj2Var, wf9Var);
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
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        switch (this.Q) {
            case 0:
                if (((ps0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, mj2Var, wf9Var);
            default:
                return super.n0(i, mj2Var, wf9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        switch (this.Q) {
            case 1:
                x32 x32Var = new x32(this, recyclerView.getContext());
                x32Var.a = i;
                v0(x32Var);
                return;
            case 2:
                f72 f72Var = new f72(this, recyclerView.getContext());
                f72Var.a = i;
                v0(f72Var);
                return;
            default:
                super.u0(recyclerView, wf9Var, i);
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

    public js0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    public js0(p22 p22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = p22Var;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class js0 extends ac5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public js0(peb pebVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = pebVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((peb) this.R).M1 != null && hi6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(yj2 yj2Var, bh9 bh9Var) {
        switch (this.Q) {
            case 3:
                super.a0(yj2Var, bh9Var);
                ay4 ay4Var = (ay4) this.R;
                if (ay4Var.V) {
                    ay4Var.V = false;
                    ay4Var.a();
                    return;
                }
                return;
            default:
                super.a0(yj2Var, bh9Var);
                return;
        }
    }

    @Override
    public final boolean e() {
        switch (this.Q) {
            case 2:
                if (!((ChatAttachAlertPhotoLayout) this.R).n1 && super.e()) {
                    return true;
                }
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        switch (this.Q) {
            case 0:
                if (((ps0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, yj2Var, bh9Var);
            default:
                return super.n0(i, yj2Var, bh9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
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
                super.u0(recyclerView, bh9Var, i);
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

    @Override
    public final void y0(bh9 bh9Var, int[] iArr) {
        switch (this.Q) {
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (chatAttachAlertPhotoLayout.D0()) {
                    int height = chatAttachAlertPhotoLayout.Q.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    return;
                }
                super.y0(bh9Var, iArr);
                return;
            default:
                super.y0(bh9Var, iArr);
                return;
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

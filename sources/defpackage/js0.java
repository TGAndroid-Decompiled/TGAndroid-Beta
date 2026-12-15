package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class js0 extends yb5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public js0(meb mebVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = mebVar;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                if (((meb) this.R).M1 != null && fi6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(yj2 yj2Var, yg9 yg9Var) {
        switch (this.Q) {
            case 3:
                super.a0(yj2Var, yg9Var);
                yx4 yx4Var = (yx4) this.R;
                if (yx4Var.V) {
                    yx4Var.V = false;
                    yx4Var.a();
                    return;
                }
                return;
            default:
                super.a0(yj2Var, yg9Var);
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
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        switch (this.Q) {
            case 0:
                if (((ps0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, yj2Var, yg9Var);
            default:
                return super.n0(i, yj2Var, yg9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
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
                super.u0(recyclerView, yg9Var, i);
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
    public final void y0(yg9 yg9Var, int[] iArr) {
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
                super.y0(yg9Var, iArr);
                return;
            default:
                super.y0(yg9Var, iArr);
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

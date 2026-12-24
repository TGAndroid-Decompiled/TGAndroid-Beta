package defpackage;

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class r32 extends jc5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public r32(hy4 hy4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = hy4Var;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                if (((ngb) this.R).M1 != null && wi6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(yj2 yj2Var, zi9 zi9Var) {
        switch (this.Q) {
            case 2:
                super.a0(yj2Var, zi9Var);
                hy4 hy4Var = (hy4) this.R;
                if (hy4Var.V) {
                    hy4Var.V = false;
                    hy4Var.a();
                    return;
                }
                return;
            default:
                super.a0(yj2Var, zi9Var);
                return;
        }
    }

    @Override
    public final boolean e() {
        switch (this.Q) {
            case 1:
                if (!((ChatAttachAlertPhotoLayout) this.R).h1 && super.e()) {
                    return true;
                }
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        switch (this.Q) {
            case 0:
                q32 q32Var = new q32(this, recyclerView.getContext());
                q32Var.a = i;
                v0(q32Var);
                return;
            case 1:
                a72 a72Var = new a72(this, recyclerView.getContext());
                a72Var.a = i;
                v0(a72Var);
                return;
            default:
                super.u0(recyclerView, zi9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (chatAttachAlertPhotoLayout.C0()) {
                    int height = chatAttachAlertPhotoLayout.Q.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    return;
                }
                super.y0(zi9Var, iArr);
                return;
            default:
                super.y0(zi9Var, iArr);
                return;
        }
    }

    public r32(i22 i22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = i22Var;
    }

    public r32(ngb ngbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = ngbVar;
    }
}

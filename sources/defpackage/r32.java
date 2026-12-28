package defpackage;

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class r32 extends nd5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public r32(cz4 cz4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = cz4Var;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                if (((tcb) this.R).P1 != null && ki6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        switch (this.Q) {
            case 2:
                super.a0(ij2Var, hg9Var);
                cz4 cz4Var = (cz4) this.R;
                if (cz4Var.b0) {
                    cz4Var.b0 = false;
                    cz4Var.a();
                    return;
                }
                return;
            default:
                super.a0(ij2Var, hg9Var);
                return;
        }
    }

    @Override
    public final boolean e() {
        switch (this.Q) {
            case 1:
                if (!((ChatAttachAlertPhotoLayout) this.R).k1 && super.e()) {
                    return true;
                }
                return false;
            default:
                return super.e();
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.Q) {
            case 0:
                q32 q32Var = new q32(this, recyclerView.getContext());
                q32Var.a = i;
                v0(q32Var);
                return;
            case 1:
                y62 y62Var = new y62(this, recyclerView.getContext());
                y62Var.a = i;
                v0(y62Var);
                return;
            default:
                super.u0(recyclerView, hg9Var, i);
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
    public final void y0(hg9 hg9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (chatAttachAlertPhotoLayout.C0()) {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    return;
                }
                super.y0(hg9Var, iArr);
                return;
            default:
                super.y0(hg9Var, iArr);
                return;
        }
    }

    public r32(j22 j22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = j22Var;
    }

    public r32(tcb tcbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = tcbVar;
    }
}

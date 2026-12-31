package defpackage;

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class o22 extends va5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public o22(nw4 nw4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = nw4Var;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                if (((l7b) this.R).P1 != null && rf6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        switch (this.Q) {
            case 2:
                super.a0(xh2Var, oc9Var);
                nw4 nw4Var = (nw4) this.R;
                if (nw4Var.b0) {
                    nw4Var.b0 = false;
                    nw4Var.a();
                    return;
                }
                return;
            default:
                super.a0(xh2Var, oc9Var);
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
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.Q) {
            case 0:
                n22 n22Var = new n22(this, recyclerView.getContext());
                n22Var.a = i;
                v0(n22Var);
                return;
            case 1:
                u52 u52Var = new u52(this, recyclerView.getContext());
                u52Var.a = i;
                v0(u52Var);
                return;
            default:
                super.u0(recyclerView, oc9Var, i);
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
    public final void y0(oc9 oc9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (chatAttachAlertPhotoLayout.B0()) {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    return;
                }
                super.y0(oc9Var, iArr);
                return;
            default:
                super.y0(oc9Var, iArr);
                return;
        }
    }

    public o22(g12 g12Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = g12Var;
    }

    public o22(l7b l7bVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = l7bVar;
    }
}

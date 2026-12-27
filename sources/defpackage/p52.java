package defpackage;

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p52 extends rh5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public p52(c35 c35Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = c35Var;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                if (((bob) this.R).P1 != null && qo6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        switch (this.Q) {
            case 2:
                super.a0(vl2Var, mp9Var);
                c35 c35Var = (c35) this.R;
                if (c35Var.b0) {
                    c35Var.b0 = false;
                    c35Var.a();
                    return;
                }
                return;
            default:
                super.a0(vl2Var, mp9Var);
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
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.Q) {
            case 0:
                o52 o52Var = new o52(this, recyclerView.getContext());
                o52Var.a = i;
                v0(o52Var);
                return;
            case 1:
                y82 y82Var = new y82(this, recyclerView.getContext());
                y82Var.a = i;
                v0(y82Var);
                return;
            default:
                super.u0(recyclerView, mp9Var, i);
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
    public final void y0(mp9 mp9Var, int[] iArr) {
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
                super.y0(mp9Var, iArr);
                return;
            default:
                super.y0(mp9Var, iArr);
                return;
        }
    }

    public p52(h42 h42Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = h42Var;
    }

    public p52(bob bobVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = bobVar;
    }
}

package defpackage;

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class u52 extends wh5 {
    public final byte Q;
    public final KeyEvent.Callback R;

    public u52(g35 g35Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = g35Var;
    }

    @Override
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                if (((jnb) this.R).P1 != null && uo6.a0) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void a0(cm2 cm2Var, so9 so9Var) {
        switch (this.Q) {
            case 2:
                super.a0(cm2Var, so9Var);
                g35 g35Var = (g35) this.R;
                if (g35Var.b0) {
                    g35Var.b0 = false;
                    g35Var.a();
                    return;
                }
                return;
            default:
                super.a0(cm2Var, so9Var);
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
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.Q) {
            case 0:
                t52 t52Var = new t52(this, recyclerView.getContext());
                t52Var.a = i;
                v0(t52Var);
                return;
            case 1:
                d92 d92Var = new d92(this, recyclerView.getContext());
                d92Var.a = i;
                v0(d92Var);
                return;
            default:
                super.u0(recyclerView, so9Var, i);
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
    public final void y0(so9 so9Var, int[] iArr) {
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
                super.y0(so9Var, iArr);
                return;
            default:
                super.y0(so9Var, iArr);
                return;
        }
    }

    public u52(m42 m42Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = m42Var;
    }

    public u52(jnb jnbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = jnbVar;
    }
}

package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class pl0 implements View.OnClickListener {
    public final byte a = 0;
    public final ql0 b;

    public pl0(ql0 ql0Var) {
        this.b = ql0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ql0 ql0Var = this.b;
        switch (b) {
            case 0:
                int i = ql0Var.w + 1;
                ql0Var.w = i;
                if (i >= 10) {
                    ql0Var.setVisibility(8);
                    tla.e1 = null;
                    tla.x();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = e21.a;
                if (a.a.b(ql0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = ql0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) ql0Var.getContext(), ql0Var.n.document)) {
                            ze4.H(ql0Var.s).Z(ql0Var.n.document, "update", 3, 1);
                            ql0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        l11.u(ql0Var.getContext(), ql0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public pl0(ql0 ql0Var, LaunchActivity launchActivity) {
        this.b = ql0Var;
    }
}

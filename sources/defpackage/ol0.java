package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ol0 implements View.OnClickListener {
    public final byte a = 0;
    public final pl0 b;

    public ol0(pl0 pl0Var) {
        this.b = pl0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pl0 pl0Var = this.b;
        switch (b) {
            case 0:
                int i = pl0Var.w + 1;
                pl0Var.w = i;
                if (i >= 10) {
                    pl0Var.setVisibility(8);
                    lka.e1 = null;
                    lka.x();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = d21.a;
                if (a.a.b(pl0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = pl0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) pl0Var.getContext(), pl0Var.n.document)) {
                            pe4.H(pl0Var.s).Z(pl0Var.n.document, "update", 3, 1);
                            pl0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        k11.u(pl0Var.getContext(), pl0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ol0(pl0 pl0Var, LaunchActivity launchActivity) {
        this.b = pl0Var;
    }
}

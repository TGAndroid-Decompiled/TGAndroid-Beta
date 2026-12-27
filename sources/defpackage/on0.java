package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class on0 implements View.OnClickListener {
    public final byte a = 0;
    public final pn0 b;

    public on0(pn0 pn0Var) {
        this.b = pn0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pn0 pn0Var = this.b;
        switch (b) {
            case 0:
                int i = pn0Var.w + 1;
                pn0Var.w = i;
                if (i >= 10) {
                    pn0Var.setVisibility(8);
                    pxa.f1 = null;
                    pxa.z();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = a41.a;
                if (a.a.b(pn0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = pn0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) pn0Var.getContext(), pn0Var.n.document)) {
                            hk4.I(pn0Var.s).a0(pn0Var.n.document, "update", 3, 1);
                            pn0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        g31.u(pn0Var.getContext(), pn0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public on0(pn0 pn0Var, LaunchActivity launchActivity) {
        this.b = pn0Var;
    }
}

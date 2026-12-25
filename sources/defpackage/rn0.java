package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rn0 implements View.OnClickListener {
    public final byte a = 0;
    public final sn0 b;

    public rn0(sn0 sn0Var) {
        this.b = sn0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sn0 sn0Var = this.b;
        switch (b) {
            case 0:
                int i = sn0Var.w + 1;
                sn0Var.w = i;
                if (i >= 10) {
                    sn0Var.setVisibility(8);
                    xwa.f1 = null;
                    xwa.z();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = e41.a;
                if (a.a.b(sn0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = sn0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) sn0Var.getContext(), sn0Var.n.document)) {
                            mk4.I(sn0Var.s).a0(sn0Var.n.document, "update", 3, 1);
                            sn0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        k31.u(sn0Var.getContext(), sn0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public rn0(sn0 sn0Var, LaunchActivity launchActivity) {
        this.b = sn0Var;
    }
}

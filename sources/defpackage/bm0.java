package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class bm0 implements View.OnClickListener {
    public final byte a = 0;
    public final cm0 b;

    public bm0(cm0 cm0Var) {
        this.b = cm0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cm0 cm0Var = this.b;
        switch (b) {
            case 0:
                int i = cm0Var.w + 1;
                cm0Var.w = i;
                if (i >= 10) {
                    cm0Var.setVisibility(8);
                    doa.f1 = null;
                    doa.x();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = o21.a;
                if (a.a.b(cm0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = cm0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) cm0Var.getContext(), cm0Var.n.document)) {
                            uf4.H(cm0Var.s).Z(cm0Var.n.document, "update", 3, 1);
                            cm0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        v11.u(cm0Var.getContext(), cm0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public bm0(cm0 cm0Var, LaunchActivity launchActivity) {
        this.b = cm0Var;
    }
}

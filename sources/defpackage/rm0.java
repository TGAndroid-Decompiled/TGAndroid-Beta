package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rm0 implements View.OnClickListener {
    public final byte a = 0;
    public final sm0 b;

    public rm0(sm0 sm0Var) {
        this.b = sm0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sm0 sm0Var = this.b;
        switch (b) {
            case 0:
                int i = sm0Var.w + 1;
                sm0Var.w = i;
                if (i >= 10) {
                    sm0Var.setVisibility(8);
                    hwa.f1 = null;
                    hwa.x();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = g31.a;
                if (a.a.b(sm0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = sm0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) sm0Var.getContext(), sm0Var.n.document)) {
                            kj4.H(sm0Var.s).Z(sm0Var.n.document, "update", 3, 1);
                            sm0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        l21.u(sm0Var.getContext(), sm0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public rm0(sm0 sm0Var, LaunchActivity launchActivity) {
        this.b = sm0Var;
    }
}

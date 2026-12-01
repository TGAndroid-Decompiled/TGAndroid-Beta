package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class cl0 implements View.OnClickListener {
    public final byte a = 0;
    public final dl0 b;

    public cl0(dl0 dl0Var) {
        this.b = dl0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dl0 dl0Var = this.b;
        switch (b) {
            case 0:
                int i = dl0Var.w + 1;
                dl0Var.w = i;
                if (i >= 10) {
                    dl0Var.setVisibility(8);
                    vja.f1 = null;
                    vja.x();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = r11.a;
                if (a.a.b(dl0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = dl0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) dl0Var.getContext(), dl0Var.n.document)) {
                            vd4.H(dl0Var.s).Z(dl0Var.n.document, "update", 3, 1);
                            dl0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        y01.u(dl0Var.getContext(), dl0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public cl0(dl0 dl0Var, LaunchActivity launchActivity) {
        this.b = dl0Var;
    }
}

package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class vl0 implements View.OnClickListener {
    public final byte a = 0;
    public final wl0 b;

    public vl0(wl0 wl0Var) {
        this.b = wl0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wl0 wl0Var = this.b;
        switch (b) {
            case 0:
                int i = wl0Var.w + 1;
                wl0Var.w = i;
                if (i >= 10) {
                    wl0Var.setVisibility(8);
                    fma.e1 = null;
                    fma.x();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = j21.a;
                if (a.a.b(wl0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = wl0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) wl0Var.getContext(), wl0Var.n.document)) {
                            df4.H(wl0Var.s).Z(wl0Var.n.document, "update", 3, 1);
                            wl0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        q11.u(wl0Var.getContext(), wl0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public vl0(wl0 wl0Var, LaunchActivity launchActivity) {
        this.b = wl0Var;
    }
}

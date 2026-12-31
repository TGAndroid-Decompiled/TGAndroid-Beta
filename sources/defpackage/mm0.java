package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class mm0 implements View.OnClickListener {
    public final byte a = 0;
    public final nm0 b;

    public mm0(nm0 nm0Var) {
        this.b = nm0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nm0 nm0Var = this.b;
        switch (b) {
            case 0:
                int i = nm0Var.w + 1;
                nm0Var.w = i;
                if (i >= 10) {
                    nm0Var.setVisibility(8);
                    oia.f1 = null;
                    oia.z();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = n21.a;
                if (a.a.b(nm0Var.getContext())) {
                    ljd ljdVar = nm0Var.n;
                    if (ljdVar.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) nm0Var.getContext(), nm0Var.n.document)) {
                            le4.I(nm0Var.s).a0(nm0Var.n.document, "update", 3, 1);
                            nm0Var.a(true);
                            return;
                        }
                        return;
                    } else if (ljdVar.url != null) {
                        j4h.u(nm0Var.getContext(), nm0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public mm0(nm0 nm0Var, LaunchActivity launchActivity) {
        this.b = nm0Var;
    }
}

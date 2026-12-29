package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class sm0 implements View.OnClickListener {
    public final byte a = 0;
    public final tm0 b;

    public sm0(tm0 tm0Var) {
        this.b = tm0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tm0 tm0Var = this.b;
        switch (b) {
            case 0:
                int i = tm0Var.w + 1;
                tm0Var.w = i;
                if (i >= 10) {
                    tm0Var.setVisibility(8);
                    apa.f1 = null;
                    apa.z();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = z21.a;
                if (a.a.b(tm0Var.getContext())) {
                    ibd ibdVar = tm0Var.n;
                    if (ibdVar.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) tm0Var.getContext(), tm0Var.n.document)) {
                            pg4.I(tm0Var.s).a0(tm0Var.n.document, "update", 3, 1);
                            tm0Var.a(true);
                            return;
                        }
                        return;
                    } else if (ibdVar.url != null) {
                        f21.u(tm0Var.getContext(), tm0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public sm0(tm0 tm0Var, LaunchActivity launchActivity) {
        this.b = tm0Var;
    }
}

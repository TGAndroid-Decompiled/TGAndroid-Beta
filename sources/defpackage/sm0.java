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
                    fna.f1 = null;
                    fna.z();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = y21.a;
                if (a.a.b(tm0Var.getContext())) {
                    o8d o8dVar = tm0Var.n;
                    if (o8dVar.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) tm0Var.getContext(), tm0Var.n.document)) {
                            og4.I(tm0Var.s).a0(tm0Var.n.document, "update", 3, 1);
                            tm0Var.a(true);
                            return;
                        }
                        return;
                    } else if (o8dVar.url != null) {
                        e21.u(tm0Var.getContext(), tm0Var.n.url);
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

package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class am0 implements View.OnClickListener {
    public final byte a = 0;
    public final bm0 b;

    public am0(bm0 bm0Var) {
        this.b = bm0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bm0 bm0Var = this.b;
        switch (b) {
            case 0:
                int i = bm0Var.w + 1;
                bm0Var.w = i;
                if (i >= 10) {
                    bm0Var.setVisibility(8);
                    hqa.g1 = null;
                    hqa.z();
                    return;
                }
                return;
            default:
                a.t();
                boolean z = l21.a;
                if (a.a.b(bm0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = bm0Var.n;
                    if (tL_help_appUpdate.document instanceof TLRPC.TL_document) {
                        if (!a.a.u((Activity) bm0Var.getContext(), bm0Var.n.document)) {
                            uf4.I(bm0Var.s).a0(bm0Var.n.document, "update", 3, 1);
                            bm0Var.a(true);
                            return;
                        }
                        return;
                    } else if (tL_help_appUpdate.url != null) {
                        s11.u(bm0Var.getContext(), bm0Var.n.url);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public am0(bm0 bm0Var, LaunchActivity launchActivity) {
        this.b = bm0Var;
    }
}

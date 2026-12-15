package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class eia implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final lia b;

    public eia(lia liaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = liaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

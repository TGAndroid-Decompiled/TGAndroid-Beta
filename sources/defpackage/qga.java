package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qga implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final xga b;

    public qga(xga xgaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = xgaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

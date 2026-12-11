package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sga implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final xga b;

    public sga(xga xgaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = xgaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.ip);
    }
}

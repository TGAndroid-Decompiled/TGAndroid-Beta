package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rga implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final xga b;

    public rga(xga xgaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = xgaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.y0(this.a.country);
        return true;
    }
}

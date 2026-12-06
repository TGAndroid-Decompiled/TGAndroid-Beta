package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dga implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final kga b;

    public dga(kga kgaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = kgaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

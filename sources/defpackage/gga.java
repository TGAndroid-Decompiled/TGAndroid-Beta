package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gga implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final kga b;

    public gga(kga kgaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = kgaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.y0(this.a.country);
        return true;
    }
}

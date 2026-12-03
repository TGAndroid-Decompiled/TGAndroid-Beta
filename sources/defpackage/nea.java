package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nea implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final sea b;

    public nea(sea seaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = seaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.ip);
    }
}

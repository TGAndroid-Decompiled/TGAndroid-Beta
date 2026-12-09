package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class aha implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final fha b;

    public aha(fha fhaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = fhaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.ip);
    }
}

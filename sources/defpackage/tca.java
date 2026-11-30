package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class tca implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final yca b;

    public tca(yca ycaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = ycaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.E0(this.a.ip);
    }
}

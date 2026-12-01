package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sda implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final zda b;

    public sda(zda zdaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = zdaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

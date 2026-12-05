package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sfa implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final zfa b;

    public sfa(zfa zfaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = zfaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uqa implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final bra b;

    public uqa(bra braVar, TLRPC.TL_authorization tL_authorization) {
        this.b = braVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.z0(this.a.country);
    }
}

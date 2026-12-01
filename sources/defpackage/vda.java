package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vda implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final cea b;

    public vda(cea ceaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = ceaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

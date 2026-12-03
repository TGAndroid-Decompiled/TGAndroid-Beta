package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kea implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final rea b;

    public kea(rea reaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = reaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

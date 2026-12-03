package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nea implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final rea b;

    public nea(rea reaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = reaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.y0(this.a.country);
        return true;
    }
}

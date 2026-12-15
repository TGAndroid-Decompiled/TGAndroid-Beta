package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hia implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final lia b;

    public hia(lia liaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = liaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.y0(this.a.country);
        return true;
    }
}

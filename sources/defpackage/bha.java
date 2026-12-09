package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class bha implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final fha b;

    public bha(fha fhaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = fhaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.y0(this.a.country);
        return true;
    }
}

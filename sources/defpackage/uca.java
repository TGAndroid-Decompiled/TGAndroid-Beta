package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uca implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final yca b;

    public uca(yca ycaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = ycaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.E0(this.a.country);
        return true;
    }
}

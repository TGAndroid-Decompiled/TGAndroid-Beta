package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gia implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final nia b;

    public gia(nia niaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = niaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}

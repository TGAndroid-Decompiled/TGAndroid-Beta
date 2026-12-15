package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class cia implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final hia b;

    public cia(hia hiaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = hiaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.ip);
    }
}

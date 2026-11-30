package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nba implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final sba b;

    public nba(sba sbaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = sbaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.E0(this.a.ip);
    }
}

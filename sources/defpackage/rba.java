package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rba implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final yba b;

    public rba(yba ybaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = ybaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.E0(this.a.country);
    }
}

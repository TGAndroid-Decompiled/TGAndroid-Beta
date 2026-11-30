package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lba implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final sba b;

    public lba(sba sbaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = sbaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.E0(this.a.country);
    }
}

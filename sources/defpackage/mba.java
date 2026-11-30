package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mba implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final sba b;

    public mba(sba sbaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = sbaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.E0(this.a.country);
        return true;
    }
}

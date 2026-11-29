package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sba implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final yba b;

    public sba(yba ybaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = ybaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.E0(this.a.country);
        return true;
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vfa implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final zfa b;

    public vfa(zfa zfaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = zfaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.y0(this.a.country);
        return true;
    }
}

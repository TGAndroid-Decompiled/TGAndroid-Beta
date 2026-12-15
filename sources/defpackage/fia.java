package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fia implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final kia b;

    public fia(kia kiaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = kiaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.ip);
    }
}

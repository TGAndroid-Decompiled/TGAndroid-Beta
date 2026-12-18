package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dqa implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final kqa b;

    public dqa(kqa kqaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = kqaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.x0(this.a.country);
    }
}

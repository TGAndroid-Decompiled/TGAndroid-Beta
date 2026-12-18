package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gqa implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final kqa b;

    public gqa(kqa kqaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = kqaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.x0(this.a.country);
        return true;
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class hqa implements View.OnClickListener {
    public final k12 a;
    public final TLRPC.TL_authorization b;
    public final kqa c;

    public hqa(kqa kqaVar, k12 k12Var, TLRPC.TL_authorization tL_authorization) {
        this.c = kqaVar;
        this.a = k12Var;
        this.b = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        Switch r3 = (Switch) this.a.f;
        r3.c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.y0();
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class rra implements View.OnClickListener {
    public final a22 a;
    public final TLRPC.TL_authorization b;
    public final tra c;

    public rra(tra traVar, a22 a22Var, TLRPC.TL_authorization tL_authorization) {
        this.c = traVar;
        this.a = a22Var;
        this.b = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        Switch r3 = (Switch) this.a.f;
        r3.c(!r3.h, true);
        this.b.call_requests_disabled = !r3.h;
        this.c.A0();
    }
}

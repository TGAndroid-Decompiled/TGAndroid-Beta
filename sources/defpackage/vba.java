package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class vba implements View.OnClickListener {
    public final b02 a;
    public final TLRPC.TL_authorization b;
    public final yba c;

    public vba(yba ybaVar, b02 b02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = ybaVar;
        this.a = b02Var;
        this.b = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        Switch r3 = (Switch) this.a.f;
        r3.c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.F0();
    }
}

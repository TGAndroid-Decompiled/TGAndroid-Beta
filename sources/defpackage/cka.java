package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class cka implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final jka b;

    public cka(jka jkaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = jkaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.z0(this.a.country);
    }
}

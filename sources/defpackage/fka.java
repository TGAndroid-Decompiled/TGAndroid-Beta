package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fka implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final jka b;

    public fka(jka jkaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = jkaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.z0(this.a.country);
        return true;
    }
}

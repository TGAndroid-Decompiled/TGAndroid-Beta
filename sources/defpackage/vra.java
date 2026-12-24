package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vra implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final bsa b;

    public vra(bsa bsaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = bsaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.z0(this.a.country);
        return true;
    }
}

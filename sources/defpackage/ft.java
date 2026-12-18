package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ft implements jmb {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final ht c;

    public ft(ht htVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = htVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        ub9 ub9Var = ((et) this.a).f;
        if (ub9Var != null) {
            ub9Var.a(true, true);
        }
        cu6 cu6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        cu6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

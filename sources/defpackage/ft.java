package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ft implements n7b {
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
        jy8 jy8Var = ((et) this.a).f;
        if (jy8Var != null) {
            jy8Var.a(true, true);
        }
        zj6 zj6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        zj6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

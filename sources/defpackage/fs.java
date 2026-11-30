package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fs implements g7b {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final hs c;

    public fs(hs hsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = hsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        ay8 ay8Var = ((es) this.a).f;
        if (ay8Var != null) {
            ay8Var.a(true, true);
        }
        ej6 ej6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        ej6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

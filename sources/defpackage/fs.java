package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fs implements n8b {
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
        jz8 jz8Var = ((es) this.a).f;
        if (jz8Var != null) {
            jz8Var.a(true, true);
        }
        ik6 ik6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        ik6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

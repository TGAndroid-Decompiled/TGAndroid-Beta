package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dt implements ycb {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final ft c;

    public dt(ft ftVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = ftVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        u39 u39Var = ((ct) this.a).f;
        if (u39Var != null) {
            u39Var.a(true, true);
        }
        vn6 vn6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        vn6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

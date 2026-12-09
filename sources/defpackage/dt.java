package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dt implements ddb {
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
        f49 f49Var = ((ct) this.a).f;
        if (f49Var != null) {
            f49Var.a(true, true);
        }
        wn6 wn6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        wn6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

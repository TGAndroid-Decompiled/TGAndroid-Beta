package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class et implements keb {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final gt c;

    public et(gt gtVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gtVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        w49 w49Var = ((dt) this.a).f;
        if (w49Var != null) {
            w49Var.a(true, true);
        }
        ro6 ro6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        ro6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

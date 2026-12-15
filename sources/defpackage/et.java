package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class et implements neb {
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
        z49 z49Var = ((dt) this.a).f;
        if (z49Var != null) {
            z49Var.a(true, true);
        }
        to6 to6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        to6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class et implements qeb {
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
        c59 c59Var = ((dt) this.a).f;
        if (c59Var != null) {
            c59Var.a(true, true);
        }
        wo6 wo6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        wo6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

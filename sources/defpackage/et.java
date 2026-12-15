package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class et implements oeb {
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
        a59 a59Var = ((dt) this.a).f;
        if (a59Var != null) {
            a59Var.a(true, true);
        }
        uo6 uo6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        uo6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

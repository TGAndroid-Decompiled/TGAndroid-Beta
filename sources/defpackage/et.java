package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class et implements lgb {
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
        w69 w69Var = ((dt) this.a).f;
        if (w69Var != null) {
            w69Var.a(true, true);
        }
        kp6 kp6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        kp6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

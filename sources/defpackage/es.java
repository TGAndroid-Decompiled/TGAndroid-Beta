package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class es implements o9b {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final gs c;

    public es(gs gsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        j09 j09Var = ((ds) this.a).f;
        if (j09Var != null) {
            j09Var.a(true, true);
        }
        fl6 fl6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        fl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

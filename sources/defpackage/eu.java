package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class eu implements znb {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final gu c;

    public eu(gu guVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = guVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        id9 id9Var = ((du) this.a).f;
        if (id9Var != null) {
            id9Var.a(true, true);
        }
        fv6 fv6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        fv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

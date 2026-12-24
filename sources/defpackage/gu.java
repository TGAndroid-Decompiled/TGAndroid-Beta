package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gu implements gob {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final iu c;

    public gu(iu iuVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = iuVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        md9 md9Var = ((fu) this.a).f;
        if (md9Var != null) {
            md9Var.a(true, true);
        }
        mv6 mv6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        mv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

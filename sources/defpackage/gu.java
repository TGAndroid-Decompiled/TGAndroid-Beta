package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gu implements hnb {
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
        mc9 mc9Var = ((fu) this.a).f;
        if (mc9Var != null) {
            mc9Var.a(true, true);
        }
        jv6 jv6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        jv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

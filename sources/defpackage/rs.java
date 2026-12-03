package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rs implements kab {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final ts c;

    public rs(ts tsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = tsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        d19 d19Var = ((qs) this.a).f;
        if (d19Var != null) {
            d19Var.a(true, true);
        }
        zl6 zl6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        zl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

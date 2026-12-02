package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rs implements lab {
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
        e19 e19Var = ((qs) this.a).f;
        if (e19Var != null) {
            e19Var.a(true, true);
        }
        am6 am6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        am6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

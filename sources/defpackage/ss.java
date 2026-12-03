package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ss implements lab {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final us c;

    public ss(us usVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = usVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        e19 e19Var = ((rs) this.a).f;
        if (e19Var != null) {
            e19Var.a(true, true);
        }
        bm6 bm6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        bm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

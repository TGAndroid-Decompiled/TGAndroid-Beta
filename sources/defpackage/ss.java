package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ss implements xbb {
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
        l29 l29Var = ((rs) this.a).f;
        if (l29Var != null) {
            l29Var.a(true, true);
        }
        lm6 lm6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        lm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

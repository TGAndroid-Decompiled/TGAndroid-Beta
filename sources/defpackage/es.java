package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class es implements r9b {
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
        m09 m09Var = ((ds) this.a).f;
        if (m09Var != null) {
            m09Var.a(true, true);
        }
        gl6 gl6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        gl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

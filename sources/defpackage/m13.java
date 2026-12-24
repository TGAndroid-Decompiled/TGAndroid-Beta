package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class m13 extends to9 {
    public final ArrayList c;
    public final p13 d;

    public m13(p13 p13Var, ArrayList arrayList) {
        this.d = p13Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        o13 o13Var = (o13) vp9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        yg0 yg0Var = o13Var.a;
        o13Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        p5b p5bVar = o13Var.b;
        if (z) {
            p5bVar.l(xo6.M0(2131747893, null), false);
            yg0Var.setImageResource(2131232059);
            return;
        }
        p5bVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
            q0c f = hw3.f(stickerSetCovered.cover, l8c.U6, 1.0f, o13Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (y != null) {
                    yg0Var.o(xz5.c(y, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    yg0Var.o(xz5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            yg0Var.o(xz5.c(y, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        yg0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        o13 o13Var = new o13(viewGroup.getContext(), this.d.c0);
        o13Var.setLayoutParams(new hp9(-2, cn.M(48.0f)));
        return new vp9(o13Var);
    }
}

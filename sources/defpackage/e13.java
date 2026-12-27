package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e13 extends no9 {
    public final ArrayList c;
    public final h13 d;

    public e13(h13 h13Var, ArrayList arrayList) {
        this.d = h13Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        g13 g13Var = (g13) pp9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        vg0 vg0Var = g13Var.a;
        g13Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        i5b i5bVar = g13Var.b;
        if (z) {
            i5bVar.l(qo6.M0(2131747896, null), false);
            vg0Var.setImageResource(2131232059);
            return;
        }
        i5bVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
            j0c f = bw3.f(stickerSetCovered.cover, ord.U6, 1.0f, g13Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (y != null) {
                    vg0Var.o(oz5.c(y, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    vg0Var.o(oz5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            vg0Var.o(oz5.c(y, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        vg0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        g13 g13Var = new g13(viewGroup.getContext(), this.d.c0);
        g13Var.setLayoutParams(new bp9(-2, an.M(48.0f)));
        return new pp9(g13Var);
    }
}

package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ly2 extends lc9 {
    public final ArrayList c;
    public final oy2 d;

    public ly2(oy2 oy2Var, ArrayList arrayList) {
        this.d = oy2Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        ny2 ny2Var = (ny2) pd9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        af0 af0Var = ny2Var.a;
        ny2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        ura uraVar = ny2Var.b;
        if (z) {
            uraVar.l(pf6.M0(2131748005, null), false);
            af0Var.setImageResource(2131232052);
            return;
        }
        uraVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
            cmb f = mr3.f(stickerSetCovered.cover, xtb.a7, 1.0f, ny2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    af0Var.o(dr5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    af0Var.o(dr5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            af0Var.o(dr5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        af0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ny2 ny2Var = new ny2(viewGroup.getContext(), this.d.c0);
        ny2Var.setLayoutParams(new bd9(-2, ol.M(48.0f)));
        return new pd9(ny2Var);
    }
}

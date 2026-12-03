package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class my2 extends lc9 {
    public final ArrayList c;
    public final py2 d;

    public my2(py2 py2Var, ArrayList arrayList) {
        this.d = py2Var;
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
        oy2 oy2Var = (oy2) pd9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        bf0 bf0Var = oy2Var.a;
        oy2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        ura uraVar = oy2Var.b;
        if (z) {
            uraVar.l(qf6.M0(2131748005, null), false);
            bf0Var.setImageResource(2131232052);
            return;
        }
        uraVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
            cmb f = nr3.f(stickerSetCovered.cover, wtb.a7, 1.0f, oy2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    bf0Var.o(er5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    bf0Var.o(er5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            bf0Var.o(er5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        bf0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        oy2 oy2Var = new oy2(viewGroup.getContext(), this.d.c0);
        oy2Var.setLayoutParams(new bd9(-2, pl.M(48.0f)));
        return new pd9(oy2Var);
    }
}

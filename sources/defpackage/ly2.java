package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ly2 extends sd9 {
    public final ArrayList c;
    public final oy2 d;

    public ly2(oy2 oy2Var, ArrayList arrayList) {
        this.d = oy2Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        ny2 ny2Var = (ny2) ue9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        bf0 bf0Var = ny2Var.a;
        ny2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        gta gtaVar = ny2Var.b;
        if (z) {
            gtaVar.l(ag6.M0(2131748005, null), false);
            bf0Var.setImageResource(2131232052);
            return;
        }
        gtaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
            pnb f = nr3.f(stickerSetCovered.cover, lvb.a7, 1.0f, ny2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    bf0Var.o(lr5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    bf0Var.o(lr5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            bf0Var.o(lr5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        bf0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        ny2 ny2Var = new ny2(viewGroup.getContext(), this.d.c0);
        ny2Var.setLayoutParams(new ge9(-2, pl.M(48.0f)));
        return new ue9(ny2Var);
    }
}

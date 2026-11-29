package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ux2 extends t99 {
    public final ArrayList c;
    public final xx2 d;

    public ux2(xx2 xx2Var, ArrayList arrayList) {
        this.d = xx2Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        wx2 wx2Var = (wx2) xa9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        df0 df0Var = wx2Var.a;
        wx2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        yoa yoaVar = wx2Var.b;
        if (z) {
            yoaVar.l(nd6.M0(2131747984, null), false);
            df0Var.setImageResource(2131232050);
            return;
        }
        yoaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
            gjb f = sq3.f(stickerSetCovered.cover, brb.a7, 1.0f, wx2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (w != null) {
                    df0Var.o(ep5.c(w, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    df0Var.o(ep5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            df0Var.o(ep5.c(w, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        df0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        wx2 wx2Var = new wx2(viewGroup.getContext(), this.d.c0);
        wx2Var.setLayoutParams(new ja9(-2, hm.L(48.0f)));
        return new xa9(wx2Var);
    }
}

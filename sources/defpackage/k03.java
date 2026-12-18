package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k03 extends an9 {
    public final ArrayList c;
    public final n03 d;

    public k03(n03 n03Var, ArrayList arrayList) {
        this.d = n03Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        m03 m03Var = (m03) co9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        xf0 xf0Var = m03Var.a;
        m03Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        t3b t3bVar = m03Var.b;
        if (z) {
            t3bVar.l(on6.M0(2131747937, null), false);
            xf0Var.setImageResource(2131232058);
            return;
        }
        t3bVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
            oyb f = av3.f(stickerSetCovered.cover, j6c.U6, 1.0f, m03Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    xf0Var.o(qy5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    xf0Var.o(qy5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            xf0Var.o(qy5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        xf0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        m03 m03Var = new m03(viewGroup.getContext(), this.d.c0);
        m03Var.setLayoutParams(new on9(-2, cm.M(48.0f)));
        return new co9(m03Var);
    }
}

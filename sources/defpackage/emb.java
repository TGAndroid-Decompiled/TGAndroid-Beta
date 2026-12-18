package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class emb extends d66 {
    public int f;
    public final lmb g;

    public emb(lmb lmbVar) {
        this.g = lmbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        int i = co9Var.f;
        if (i != 3 && i == co9Var2.f) {
            lmb lmbVar = this.g;
            if (lmbVar.L1 == null) {
                return false;
            }
            int b = co9Var.b();
            int b2 = co9Var2.b();
            lmbVar.L1.documents.add(b2, lmbVar.L1.documents.remove(b));
            lmbVar.m1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(co9 co9Var, int i) {
        lmb lmbVar = this.g;
        if (i == 0 && lmbVar.o1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = l47.c0(lmbVar.o1, "").document;
            this.f = -1;
            lmbVar.o1 = null;
        } else if (i == 2) {
            lmbVar.o1 = ((pkb) co9Var.a).getSticker();
        }
    }

    @Override
    public final void r(co9 co9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, co9 co9Var, co9 co9Var2, int i, int i2, int i3) {
    }
}

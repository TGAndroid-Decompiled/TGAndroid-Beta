package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class feb extends v06 {
    public int f;
    public final meb g;

    public feb(meb mebVar) {
        this.g = mebVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        int i = bh9Var.f;
        if (i != 3 && i == bh9Var2.f) {
            meb mebVar = this.g;
            if (mebVar.I1 == null) {
                return false;
            }
            int b = bh9Var.b();
            int b2 = bh9Var2.b();
            mebVar.I1.documents.add(b2, mebVar.I1.documents.remove(b));
            mebVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(bh9 bh9Var, int i) {
        meb mebVar = this.g;
        if (i == 0 && mebVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = my6.c0(mebVar.l1, "").document;
            this.f = -1;
            mebVar.l1 = null;
        } else if (i == 2) {
            mebVar.l1 = ((rcb) bh9Var.a).getSticker();
        }
    }

    @Override
    public final void r(bh9 bh9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2, int i, int i2, int i3) {
    }
}

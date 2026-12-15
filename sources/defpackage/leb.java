package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class leb extends a16 {
    public int f;
    public final seb g;

    public leb(seb sebVar) {
        this.g = sebVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        int i = hh9Var.f;
        if (i != 3 && i == hh9Var2.f) {
            seb sebVar = this.g;
            if (sebVar.I1 == null) {
                return false;
            }
            int b = hh9Var.b();
            int b2 = hh9Var2.b();
            sebVar.I1.documents.add(b2, sebVar.I1.documents.remove(b));
            sebVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(hh9 hh9Var, int i) {
        seb sebVar = this.g;
        if (i == 0 && sebVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = sy6.c0(sebVar.l1, "").document;
            this.f = -1;
            sebVar.l1 = null;
        } else if (i == 2) {
            sebVar.l1 = ((xcb) hh9Var.a).getSticker();
        }
    }

    @Override
    public final void r(hh9 hh9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2, int i, int i2, int i3) {
    }
}

package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class j9b extends mx5 {
    public int f;
    public final q9b g;

    public j9b(q9b q9bVar) {
        this.g = q9bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2) {
        int i = vc9Var.f;
        if (i != 3 && i == vc9Var2.f) {
            q9b q9bVar = this.g;
            if (q9bVar.I1 == null) {
                return false;
            }
            int b = vc9Var.b();
            int b2 = vc9Var2.b();
            q9bVar.I1.documents.add(b2, q9bVar.I1.documents.remove(b));
            q9bVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(vc9 vc9Var, int i) {
        q9b q9bVar = this.g;
        if (i == 0 && q9bVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = nv6.c0(q9bVar.l1, "").document;
            this.f = -1;
            q9bVar.l1 = null;
        } else if (i == 2) {
            q9bVar.l1 = ((u7b) vc9Var.a).getSticker();
        }
    }

    @Override
    public final void r(vc9 vc9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2, int i, int i2, int i3) {
    }
}

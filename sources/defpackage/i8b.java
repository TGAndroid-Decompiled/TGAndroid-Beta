package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class i8b extends ow5 {
    public int f;
    public final p8b g;

    public i8b(p8b p8bVar) {
        this.g = p8bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        int i = ub9Var.f;
        if (i != 3 && i == ub9Var2.f) {
            p8b p8bVar = this.g;
            if (p8bVar.M1 == null) {
                return false;
            }
            int b = ub9Var.b();
            int b2 = ub9Var2.b();
            p8bVar.M1.documents.add(b2, p8bVar.M1.documents.remove(b));
            p8bVar.n1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(ub9 ub9Var, int i) {
        p8b p8bVar = this.g;
        if (i == 0 && p8bVar.p1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = qu6.c0(p8bVar.p1, "").document;
            this.f = -1;
            p8bVar.p1 = null;
        } else if (i == 2) {
            p8bVar.p1 = ((s6b) ub9Var.a).getSticker();
        }
    }

    @Override
    public final void r(ub9 ub9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2, int i, int i2, int i3) {
    }
}

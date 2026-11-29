package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class i7b extends gw5 {
    public int f;
    public final p7b g;

    public i7b(p7b p7bVar) {
        this.g = p7bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        int i = xa9Var.f;
        if (i != 3 && i == xa9Var2.f) {
            p7b p7bVar = this.g;
            if (p7bVar.M1 == null) {
                return false;
            }
            int b = xa9Var.b();
            int b2 = xa9Var2.b();
            p7bVar.M1.documents.add(b2, p7bVar.M1.documents.remove(b));
            p7bVar.n1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(xa9 xa9Var, int i) {
        p7b p7bVar = this.g;
        if (i == 0 && p7bVar.p1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = iu6.c0(p7bVar.p1, "").document;
            this.f = -1;
            p7bVar.p1 = null;
        } else if (i == 2) {
            p7bVar.p1 = ((t5b) xa9Var.a).getSticker();
        }
    }

    @Override
    public final void r(xa9 xa9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2, int i, int i2, int i3) {
    }
}

package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class b7b extends lv5 {
    public int f;
    public final i7b g;

    public b7b(i7b i7bVar) {
        this.g = i7bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        int i = na9Var.f;
        if (i != 3 && i == na9Var2.f) {
            i7b i7bVar = this.g;
            if (i7bVar.M1 == null) {
                return false;
            }
            int b = na9Var.b();
            int b2 = na9Var2.b();
            i7bVar.M1.documents.add(b2, i7bVar.M1.documents.remove(b));
            i7bVar.n1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(na9 na9Var, int i) {
        i7b i7bVar = this.g;
        if (i == 0 && i7bVar.p1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = ot6.c0(i7bVar.p1, "").document;
            this.f = -1;
            i7bVar.p1 = null;
        } else if (i == 2) {
            i7bVar.p1 = ((m5b) na9Var.a).getSticker();
        }
    }

    @Override
    public final void r(na9 na9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, na9 na9Var, na9 na9Var2, int i, int i2, int i3) {
    }
}

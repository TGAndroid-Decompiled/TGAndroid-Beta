package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class m9b extends nx5 {
    public int f;
    public final t9b g;

    public m9b(t9b t9bVar) {
        this.g = t9bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        int i = yc9Var.f;
        if (i != 3 && i == yc9Var2.f) {
            t9b t9bVar = this.g;
            if (t9bVar.I1 == null) {
                return false;
            }
            int b = yc9Var.b();
            int b2 = yc9Var2.b();
            t9bVar.I1.documents.add(b2, t9bVar.I1.documents.remove(b));
            t9bVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(yc9 yc9Var, int i) {
        t9b t9bVar = this.g;
        if (i == 0 && t9bVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = ov6.c0(t9bVar.l1, "").document;
            this.f = -1;
            t9bVar.l1 = null;
        } else if (i == 2) {
            t9bVar.l1 = ((x7b) yc9Var.a).getSticker();
        }
    }

    @Override
    public final void r(yc9 yc9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
    }
}

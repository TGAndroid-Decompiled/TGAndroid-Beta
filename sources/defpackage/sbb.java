package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class sbb extends sy5 {
    public int f;
    public final zbb g;

    public sbb(zbb zbbVar) {
        this.g = zbbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        int i = ue9Var.f;
        if (i != 3 && i == ue9Var2.f) {
            zbb zbbVar = this.g;
            if (zbbVar.I1 == null) {
                return false;
            }
            int b = ue9Var.b();
            int b2 = ue9Var2.b();
            zbbVar.I1.documents.add(b2, zbbVar.I1.documents.remove(b));
            zbbVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(ue9 ue9Var, int i) {
        zbb zbbVar = this.g;
        if (i == 0 && zbbVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = sw6.c0(zbbVar.l1, "").document;
            this.f = -1;
            zbbVar.l1 = null;
        } else if (i == 2) {
            zbbVar.l1 = ((eab) ue9Var.a).getSticker();
        }
    }

    @Override
    public final void r(ue9 ue9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2, int i, int i2, int i3) {
    }
}

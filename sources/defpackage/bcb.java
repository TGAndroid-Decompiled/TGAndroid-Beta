package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class bcb extends xy5 {
    public int f;
    public final icb g;

    public bcb(icb icbVar) {
        this.g = icbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        int i = ef9Var.f;
        if (i != 3 && i == ef9Var2.f) {
            icb icbVar = this.g;
            if (icbVar.I1 == null) {
                return false;
            }
            int b = ef9Var.b();
            int b2 = ef9Var2.b();
            icbVar.I1.documents.add(b2, icbVar.I1.documents.remove(b));
            icbVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(ef9 ef9Var, int i) {
        icb icbVar = this.g;
        if (i == 0 && icbVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = yw6.c0(icbVar.l1, "").document;
            this.f = -1;
            icbVar.l1 = null;
        } else if (i == 2) {
            icbVar.l1 = ((nab) ef9Var.a).getSticker();
        }
    }

    @Override
    public final void r(ef9 ef9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2, int i, int i2, int i3) {
    }
}

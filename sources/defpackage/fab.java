package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class fab extends gy5 {
    public int f;
    public final mab g;

    public fab(mab mabVar) {
        this.g = mabVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        int i = od9Var.f;
        if (i != 3 && i == od9Var2.f) {
            mab mabVar = this.g;
            if (mabVar.I1 == null) {
                return false;
            }
            int b = od9Var.b();
            int b2 = od9Var2.b();
            mabVar.I1.documents.add(b2, mabVar.I1.documents.remove(b));
            mabVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(od9 od9Var, int i) {
        mab mabVar = this.g;
        if (i == 0 && mabVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = gw6.c0(mabVar.l1, "").document;
            this.f = -1;
            mabVar.l1 = null;
        } else if (i == 2) {
            mabVar.l1 = ((q8b) od9Var.a).getSticker();
        }
    }

    @Override
    public final void r(od9 od9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, od9 od9Var, od9 od9Var2, int i, int i2, int i3) {
    }
}

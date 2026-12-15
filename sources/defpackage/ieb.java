package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class ieb extends x06 {
    public int f;
    public final peb g;

    public ieb(peb pebVar) {
        this.g = pebVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        int i = eh9Var.f;
        if (i != 3 && i == eh9Var2.f) {
            peb pebVar = this.g;
            if (pebVar.I1 == null) {
                return false;
            }
            int b = eh9Var.b();
            int b2 = eh9Var2.b();
            pebVar.I1.documents.add(b2, pebVar.I1.documents.remove(b));
            pebVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(eh9 eh9Var, int i) {
        peb pebVar = this.g;
        if (i == 0 && pebVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = py6.c0(pebVar.l1, "").document;
            this.f = -1;
            pebVar.l1 = null;
        } else if (i == 2) {
            pebVar.l1 = ((ucb) eh9Var.a).getSticker();
        }
    }

    @Override
    public final void r(eh9 eh9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2, int i, int i2, int i3) {
    }
}

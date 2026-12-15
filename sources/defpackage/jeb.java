package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class jeb extends y06 {
    public int f;
    public final qeb g;

    public jeb(qeb qebVar) {
        this.g = qebVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        int i = fh9Var.f;
        if (i != 3 && i == fh9Var2.f) {
            qeb qebVar = this.g;
            if (qebVar.I1 == null) {
                return false;
            }
            int b = fh9Var.b();
            int b2 = fh9Var2.b();
            qebVar.I1.documents.add(b2, qebVar.I1.documents.remove(b));
            qebVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(fh9 fh9Var, int i) {
        qeb qebVar = this.g;
        if (i == 0 && qebVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = qy6.c0(qebVar.l1, "").document;
            this.f = -1;
            qebVar.l1 = null;
        } else if (i == 2) {
            qebVar.l1 = ((vcb) fh9Var.a).getSticker();
        }
    }

    @Override
    public final void r(fh9 fh9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2, int i, int i2, int i3) {
    }
}

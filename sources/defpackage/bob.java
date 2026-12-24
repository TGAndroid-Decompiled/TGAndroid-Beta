package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tlgen.TLMethod_stickers_changeStickerPosition;
public final class bob extends l76 {
    public int f;
    public final iob g;

    public bob(iob iobVar) {
        this.g = iobVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        int i = vp9Var.f;
        if (i != 3 && i == vp9Var2.f) {
            iob iobVar = this.g;
            if (iobVar.L1 == null) {
                return false;
            }
            int b = vp9Var.b();
            int b2 = vp9Var2.b();
            iobVar.L1.documents.add(b2, iobVar.L1.documents.remove(b));
            iobVar.m1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(vp9 vp9Var, int i) {
        iob iobVar = this.g;
        if (i == 0 && iobVar.o1 != null && this.f > 0) {
            TLMethod_stickers_changeStickerPosition tLMethod_stickers_changeStickerPosition = new TLMethod_stickers_changeStickerPosition();
            tLMethod_stickers_changeStickerPosition.position = this.f;
            tLMethod_stickers_changeStickerPosition.sticker = x57.d0(iobVar.o1, "").document;
            this.f = -1;
            iobVar.o1 = null;
        } else if (i == 2) {
            iobVar.o1 = ((mmb) vp9Var.a).getSticker();
        }
    }

    @Override
    public final void r(vp9 vp9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2, int i, int i2, int i3) {
    }
}

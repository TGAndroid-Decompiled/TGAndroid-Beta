package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tlgen.TLMethod_stickers_changeStickerPosition;
public final class ggb extends l16 {
    public int f;
    public final ngb g;

    public ggb(ngb ngbVar) {
        this.g = ngbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        int i = cj9Var.f;
        if (i != 3 && i == cj9Var2.f) {
            ngb ngbVar = this.g;
            if (ngbVar.I1 == null) {
                return false;
            }
            int b = cj9Var.b();
            int b2 = cj9Var2.b();
            ngbVar.I1.documents.add(b2, ngbVar.I1.documents.remove(b));
            ngbVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(cj9 cj9Var, int i) {
        ngb ngbVar = this.g;
        if (i == 0 && ngbVar.l1 != null && this.f > 0) {
            TLMethod_stickers_changeStickerPosition tLMethod_stickers_changeStickerPosition = new TLMethod_stickers_changeStickerPosition();
            tLMethod_stickers_changeStickerPosition.position = this.f;
            tLMethod_stickers_changeStickerPosition.sticker = uz6.d0(ngbVar.l1, "").document;
            this.f = -1;
            ngbVar.l1 = null;
        } else if (i == 2) {
            ngbVar.l1 = ((reb) cj9Var.a).getSticker();
        }
    }

    @Override
    public final void r(cj9 cj9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
    }
}

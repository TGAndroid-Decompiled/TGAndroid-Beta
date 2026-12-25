package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tlgen.TLMethod_stickers_changeStickerPosition;
public final class cnb extends i76 {
    public int f;
    public final jnb g;

    public cnb(jnb jnbVar) {
        this.g = jnbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        int i = vo9Var.f;
        if (i != 3 && i == vo9Var2.f) {
            jnb jnbVar = this.g;
            if (jnbVar.L1 == null) {
                return false;
            }
            int b = vo9Var.b();
            int b2 = vo9Var2.b();
            jnbVar.L1.documents.add(b2, jnbVar.L1.documents.remove(b));
            jnbVar.m1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(vo9 vo9Var, int i) {
        jnb jnbVar = this.g;
        if (i == 0 && jnbVar.o1 != null && this.f > 0) {
            TLMethod_stickers_changeStickerPosition tLMethod_stickers_changeStickerPosition = new TLMethod_stickers_changeStickerPosition();
            tLMethod_stickers_changeStickerPosition.position = this.f;
            tLMethod_stickers_changeStickerPosition.sticker = i57.d0(jnbVar.o1, "").document;
            this.f = -1;
            jnbVar.o1 = null;
        } else if (i == 2) {
            jnbVar.o1 = ((nlb) vo9Var.a).getSticker();
        }
    }

    @Override
    public final void r(vo9 vo9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
    }
}

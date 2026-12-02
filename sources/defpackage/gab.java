package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class gab extends hy5 {
    public int f;
    public final nab g;

    public gab(nab nabVar) {
        this.g = nabVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        int i = pd9Var.f;
        if (i != 3 && i == pd9Var2.f) {
            nab nabVar = this.g;
            if (nabVar.I1 == null) {
                return false;
            }
            int b = pd9Var.b();
            int b2 = pd9Var2.b();
            nabVar.I1.documents.add(b2, nabVar.I1.documents.remove(b));
            nabVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        nab nabVar = this.g;
        if (i == 0 && nabVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = hw6.c0(nabVar.l1, "").document;
            this.f = -1;
            nabVar.l1 = null;
        } else if (i == 2) {
            nabVar.l1 = ((r8b) pd9Var.a).getSticker();
        }
    }

    @Override
    public final void r(pd9 pd9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2, int i, int i2, int i3) {
    }
}

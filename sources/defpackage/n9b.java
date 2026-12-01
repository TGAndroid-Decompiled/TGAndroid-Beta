package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class n9b extends mx5 {
    public int f;
    public final u9b g;

    public n9b(u9b u9bVar) {
        this.g = u9bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2) {
        int i = zc9Var.f;
        if (i != 3 && i == zc9Var2.f) {
            u9b u9bVar = this.g;
            if (u9bVar.I1 == null) {
                return false;
            }
            int b = zc9Var.b();
            int b2 = zc9Var2.b();
            u9bVar.I1.documents.add(b2, u9bVar.I1.documents.remove(b));
            u9bVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(zc9 zc9Var, int i) {
        u9b u9bVar = this.g;
        if (i == 0 && u9bVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = nv6.c0(u9bVar.l1, "").document;
            this.f = -1;
            u9bVar.l1 = null;
        } else if (i == 2) {
            u9bVar.l1 = ((y7b) zc9Var.a).getSticker();
        }
    }

    @Override
    public final void r(zc9 zc9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2, int i, int i2, int i3) {
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class vl9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final em9 e;

    public vl9(em9 em9Var, int i, int i2, int i3, int i4) {
        this.e = em9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock N4;
        em9 em9Var = this.e;
        ArrayList arrayList = em9Var.t3;
        int i2 = this.a;
        mk0 mk0Var = (mk0) arrayList.get(i2);
        ArrayList arrayList2 = em9Var.t3;
        int i3 = this.b;
        mk0 mk0Var2 = (mk0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = mk0Var.b;
        TL_iv.PageBlock pageBlock2 = mk0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock N42 = em9Var.N4(mk0Var, this.c, i);
        if (i2 == i3) {
            N4 = null;
        } else {
            N4 = em9Var.N4(mk0Var2, 0, i4);
        }
        if (N42 != null) {
            mk0Var.b = N42;
        }
        if (N4 != null) {
            mk0Var2.b = N4;
        }
        try {
            ArrayList<TL_iv.PageBlock> X2 = em9Var.X2(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> z2 = em9Var.z2(i2, i3);
            ArrayList<TLRPC.Document> y2 = em9Var.y2(i2, i3);
            mk0Var.b = pageBlock;
            mk0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = X2;
            richMessage.photos = z2;
            richMessage.documents = y2;
            return richMessage;
        } catch (Throwable th) {
            mk0Var.b = pageBlock;
            mk0Var2.b = pageBlock2;
            throw th;
        }
    }
}

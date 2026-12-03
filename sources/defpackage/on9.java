package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class on9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final xn9 e;

    public on9(xn9 xn9Var, int i, int i2, int i3, int i4) {
        this.e = xn9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock R4;
        xn9 xn9Var = this.e;
        ArrayList arrayList = xn9Var.t3;
        int i2 = this.a;
        kl0 kl0Var = (kl0) arrayList.get(i2);
        ArrayList arrayList2 = xn9Var.t3;
        int i3 = this.b;
        kl0 kl0Var2 = (kl0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = kl0Var.b;
        TL_iv.PageBlock pageBlock2 = kl0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock R42 = xn9Var.R4(kl0Var, this.c, i);
        if (i2 == i3) {
            R4 = null;
        } else {
            R4 = xn9Var.R4(kl0Var2, 0, i4);
        }
        if (R42 != null) {
            kl0Var.b = R42;
        }
        if (R4 != null) {
            kl0Var2.b = R4;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = xn9Var.b3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = xn9Var.D2(i2, i3);
            ArrayList<TLRPC.Document> C2 = xn9Var.C2(i2, i3);
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            throw th;
        }
    }
}

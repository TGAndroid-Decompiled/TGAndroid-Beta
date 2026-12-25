package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ry9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final az9 e;

    public ry9(az9 az9Var, int i, int i2, int i3, int i4) {
        this.e = az9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock T4;
        az9 az9Var = this.e;
        ArrayList arrayList = az9Var.w3;
        int i2 = this.a;
        mn0 mn0Var = (mn0) arrayList.get(i2);
        ArrayList arrayList2 = az9Var.w3;
        int i3 = this.b;
        mn0 mn0Var2 = (mn0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = mn0Var.b;
        TL_iv.PageBlock pageBlock2 = mn0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock T42 = az9Var.T4(mn0Var, this.c, i);
        if (i2 == i3) {
            T4 = null;
        } else {
            T4 = az9Var.T4(mn0Var2, 0, i4);
        }
        if (T42 != null) {
            mn0Var.b = T42;
        }
        if (T4 != null) {
            mn0Var2.b = T4;
        }
        try {
            ArrayList<TL_iv.PageBlock> d3 = az9Var.d3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = az9Var.F2(i2, i3);
            ArrayList<TLRPC.Document> E2 = az9Var.E2(i2, i3);
            mn0Var.b = pageBlock;
            mn0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = d3;
            richMessage.photos = F2;
            richMessage.documents = E2;
            return richMessage;
        } catch (Throwable th) {
            mn0Var.b = pageBlock;
            mn0Var2.b = pageBlock2;
            throw th;
        }
    }
}

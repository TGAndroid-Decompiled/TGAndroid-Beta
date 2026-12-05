package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class uo9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final dp9 e;

    public uo9(dp9 dp9Var, int i, int i2, int i3, int i4) {
        this.e = dp9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock Q4;
        dp9 dp9Var = this.e;
        ArrayList arrayList = dp9Var.t3;
        int i2 = this.a;
        kl0 kl0Var = (kl0) arrayList.get(i2);
        ArrayList arrayList2 = dp9Var.t3;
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
        TL_iv.PageBlock Q42 = dp9Var.Q4(kl0Var, this.c, i);
        if (i2 == i3) {
            Q4 = null;
        } else {
            Q4 = dp9Var.Q4(kl0Var2, 0, i4);
        }
        if (Q42 != null) {
            kl0Var.b = Q42;
        }
        if (Q4 != null) {
            kl0Var2.b = Q4;
        }
        try {
            ArrayList<TL_iv.PageBlock> a3 = dp9Var.a3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> C2 = dp9Var.C2(i2, i3);
            ArrayList<TLRPC.Document> B2 = dp9Var.B2(i2, i3);
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = a3;
            richMessage.photos = C2;
            richMessage.documents = B2;
            return richMessage;
        } catch (Throwable th) {
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            throw th;
        }
    }
}

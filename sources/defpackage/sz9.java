package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class sz9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final b0a e;

    public sz9(b0a b0aVar, int i, int i2, int i3, int i4) {
        this.e = b0aVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock S4;
        b0a b0aVar = this.e;
        ArrayList arrayList = b0aVar.w3;
        int i2 = this.a;
        nn0 nn0Var = (nn0) arrayList.get(i2);
        ArrayList arrayList2 = b0aVar.w3;
        int i3 = this.b;
        nn0 nn0Var2 = (nn0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = nn0Var.b;
        TL_iv.PageBlock pageBlock2 = nn0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock S42 = b0aVar.S4(nn0Var, this.c, i);
        if (i2 == i3) {
            S4 = null;
        } else {
            S4 = b0aVar.S4(nn0Var2, 0, i4);
        }
        if (S42 != null) {
            nn0Var.b = S42;
        }
        if (S4 != null) {
            nn0Var2.b = S4;
        }
        try {
            ArrayList<TL_iv.PageBlock> c3 = b0aVar.c3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> E2 = b0aVar.E2(i2, i3);
            ArrayList<TLRPC.Document> D2 = b0aVar.D2(i2, i3);
            nn0Var.b = pageBlock;
            nn0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = c3;
            richMessage.photos = E2;
            richMessage.documents = D2;
            return richMessage;
        } catch (Throwable th) {
            nn0Var.b = pageBlock;
            nn0Var2.b = pageBlock2;
            throw th;
        }
    }
}

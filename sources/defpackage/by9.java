package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class by9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final ky9 e;

    public by9(ky9 ky9Var, int i, int i2, int i3, int i4) {
        this.e = ky9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock R4;
        ky9 ky9Var = this.e;
        ArrayList arrayList = ky9Var.x3;
        int i2 = this.a;
        mm0 mm0Var = (mm0) arrayList.get(i2);
        ArrayList arrayList2 = ky9Var.x3;
        int i3 = this.b;
        mm0 mm0Var2 = (mm0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = mm0Var.b;
        TL_iv.PageBlock pageBlock2 = mm0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock R42 = ky9Var.R4(mm0Var, this.c, i);
        if (i2 == i3) {
            R4 = null;
        } else {
            R4 = ky9Var.R4(mm0Var2, 0, i4);
        }
        if (R42 != null) {
            mm0Var.b = R42;
        }
        if (R4 != null) {
            mm0Var2.b = R4;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = ky9Var.b3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = ky9Var.D2(i2, i3);
            ArrayList<TLRPC.Document> C2 = ky9Var.C2(i2, i3);
            mm0Var.b = pageBlock;
            mm0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            mm0Var.b = pageBlock;
            mm0Var2.b = pageBlock2;
            throw th;
        }
    }
}

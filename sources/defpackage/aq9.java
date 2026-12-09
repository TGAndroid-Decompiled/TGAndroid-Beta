package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class aq9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final jq9 e;

    public aq9(jq9 jq9Var, int i, int i2, int i3, int i4) {
        this.e = jq9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock R4;
        jq9 jq9Var = this.e;
        ArrayList arrayList = jq9Var.u3;
        int i2 = this.a;
        vl0 vl0Var = (vl0) arrayList.get(i2);
        ArrayList arrayList2 = jq9Var.u3;
        int i3 = this.b;
        vl0 vl0Var2 = (vl0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        TL_iv.PageBlock pageBlock2 = vl0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock R42 = jq9Var.R4(vl0Var, this.c, i);
        if (i2 == i3) {
            R4 = null;
        } else {
            R4 = jq9Var.R4(vl0Var2, 0, i4);
        }
        if (R42 != null) {
            vl0Var.b = R42;
        }
        if (R4 != null) {
            vl0Var2.b = R4;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = jq9Var.b3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = jq9Var.D2(i2, i3);
            ArrayList<TLRPC.Document> C2 = jq9Var.C2(i2, i3);
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            throw th;
        }
    }
}

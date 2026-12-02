package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class pn9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final yn9 e;

    public pn9(yn9 yn9Var, int i, int i2, int i3, int i4) {
        this.e = yn9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock R4;
        yn9 yn9Var = this.e;
        ArrayList arrayList = yn9Var.t3;
        int i2 = this.a;
        jl0 jl0Var = (jl0) arrayList.get(i2);
        ArrayList arrayList2 = yn9Var.t3;
        int i3 = this.b;
        jl0 jl0Var2 = (jl0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = jl0Var.b;
        TL_iv.PageBlock pageBlock2 = jl0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock R42 = yn9Var.R4(jl0Var, this.c, i);
        if (i2 == i3) {
            R4 = null;
        } else {
            R4 = yn9Var.R4(jl0Var2, 0, i4);
        }
        if (R42 != null) {
            jl0Var.b = R42;
        }
        if (R4 != null) {
            jl0Var2.b = R4;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = yn9Var.b3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = yn9Var.D2(i2, i3);
            ArrayList<TLRPC.Document> C2 = yn9Var.C2(i2, i3);
            jl0Var.b = pageBlock;
            jl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            jl0Var.b = pageBlock;
            jl0Var2.b = pageBlock2;
            throw th;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class lz9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final uz9 e;

    public lz9(uz9 uz9Var, int i, int i2, int i3, int i4) {
        this.e = uz9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final r7c a() {
        int i;
        TL_iv.PageBlock T4;
        uz9 uz9Var = this.e;
        ArrayList arrayList = uz9Var.w3;
        int i2 = this.a;
        jn0 jn0Var = (jn0) arrayList.get(i2);
        ArrayList arrayList2 = uz9Var.w3;
        int i3 = this.b;
        jn0 jn0Var2 = (jn0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = jn0Var.b;
        TL_iv.PageBlock pageBlock2 = jn0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock T42 = uz9Var.T4(jn0Var, this.c, i);
        if (i2 == i3) {
            T4 = null;
        } else {
            T4 = uz9Var.T4(jn0Var2, 0, i4);
        }
        if (T42 != null) {
            jn0Var.b = T42;
        }
        if (T4 != null) {
            jn0Var2.b = T4;
        }
        try {
            ArrayList<TL_iv.PageBlock> d3 = uz9Var.d3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = uz9Var.F2(i2, i3);
            ArrayList<TLRPC.Document> E2 = uz9Var.E2(i2, i3);
            jn0Var.b = pageBlock;
            jn0Var2.b = pageBlock2;
            r7c r7cVar = new r7c();
            r7cVar.blocks = d3;
            r7cVar.photos = F2;
            r7cVar.documents = E2;
            return r7cVar;
        } catch (Throwable th) {
            jn0Var.b = pageBlock;
            jn0Var2.b = pageBlock2;
            throw th;
        }
    }
}

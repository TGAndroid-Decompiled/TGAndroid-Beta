package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fm9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final om9 e;

    public fm9(om9 om9Var, int i, int i2, int i3, int i4) {
        this.e = om9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final trc a() {
        int i;
        wjc T4;
        om9 om9Var = this.e;
        ArrayList arrayList = om9Var.w3;
        int i2 = this.a;
        hm0 hm0Var = (hm0) arrayList.get(i2);
        ArrayList arrayList2 = om9Var.w3;
        int i3 = this.b;
        hm0 hm0Var2 = (hm0) arrayList2.get(i3);
        wjc wjcVar = hm0Var.b;
        wjc wjcVar2 = hm0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        wjc T42 = om9Var.T4(hm0Var, this.c, i);
        if (i2 == i3) {
            T4 = null;
        } else {
            T4 = om9Var.T4(hm0Var2, 0, i4);
        }
        if (T42 != null) {
            hm0Var.b = T42;
        }
        if (T4 != null) {
            hm0Var2.b = T4;
        }
        try {
            ArrayList<wjc> d3 = om9Var.d3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = om9Var.F2(i2, i3);
            ArrayList<TLRPC.Document> E2 = om9Var.E2(i2, i3);
            hm0Var.b = wjcVar;
            hm0Var2.b = wjcVar2;
            trc trcVar = new trc();
            trcVar.blocks = d3;
            trcVar.photos = F2;
            trcVar.documents = E2;
            return trcVar;
        } catch (Throwable th) {
            hm0Var.b = wjcVar;
            hm0Var2.b = wjcVar2;
            throw th;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class vr4 implements fw2 {
    public final byte a;
    public final Object b;

    public vr4(cw2 cw2Var, dw2 dw2Var) {
        this.a = (byte) 3;
        this.b = dw2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                wr4 wr4Var = (wr4) obj;
                if (wr4Var == null) {
                    wr4Var = new wr4(-3);
                }
                ((u37) this.b).M(wr4Var);
                return;
            case 1:
                wr4 wr4Var2 = (wr4) obj;
                synchronized (xr4.c) {
                    lva lvaVar = xr4.d;
                    ArrayList arrayList = (ArrayList) lvaVar.get((String) this.b);
                    if (arrayList != null) {
                        lvaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((fw2) arrayList.get(i)).accept(wr4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((lj0) ((mh0) this.b).b).b((qj0) obj, arrayList2);
                return;
            default:
                ((dw2) this.b).d((qj0) obj);
                return;
        }
    }

    public vr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

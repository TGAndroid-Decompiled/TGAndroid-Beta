package defpackage;

import java.util.ArrayList;
public final class ss4 implements pv2 {
    public final byte a;
    public final Object b;

    public ss4(mv2 mv2Var, nv2 nv2Var) {
        this.a = (byte) 3;
        this.b = nv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ts4 ts4Var = (ts4) obj;
                if (ts4Var == null) {
                    ts4Var = new ts4(-3);
                }
                ((c57) this.b).F(ts4Var);
                return;
            case 1:
                ts4 ts4Var2 = (ts4) obj;
                synchronized (us4.c) {
                    qva qvaVar = us4.d;
                    ArrayList arrayList = (ArrayList) qvaVar.get((String) this.b);
                    if (arrayList != null) {
                        qvaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((pv2) arrayList.get(i)).accept(ts4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((bk0) ((ag0) this.b).b).e((fk0) obj, arrayList2);
                return;
            default:
                ((nv2) this.b).b((fk0) obj);
                return;
        }
    }

    public ss4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

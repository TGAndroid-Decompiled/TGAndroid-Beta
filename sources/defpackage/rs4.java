package defpackage;

import java.util.ArrayList;
public final class rs4 implements ov2 {
    public final byte a;
    public final Object b;

    public rs4(lv2 lv2Var, mv2 mv2Var) {
        this.a = (byte) 3;
        this.b = mv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ss4 ss4Var = (ss4) obj;
                if (ss4Var == null) {
                    ss4Var = new ss4(-3);
                }
                ((v37) this.b).F(ss4Var);
                return;
            case 1:
                ss4 ss4Var2 = (ss4) obj;
                synchronized (ts4.c) {
                    wta wtaVar = ts4.d;
                    ArrayList arrayList = (ArrayList) wtaVar.get((String) this.b);
                    if (arrayList != null) {
                        wtaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((ov2) arrayList.get(i)).accept(ss4Var2);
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
                ((mv2) this.b).b((fk0) obj);
                return;
        }
    }

    public rs4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

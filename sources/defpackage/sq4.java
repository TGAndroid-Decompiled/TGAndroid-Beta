package defpackage;

import java.util.ArrayList;
public final class sq4 implements mv2 {
    public final byte a;
    public final Object b;

    public sq4(jv2 jv2Var, kv2 kv2Var) {
        this.a = (byte) 3;
        this.b = kv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                tq4 tq4Var = (tq4) obj;
                if (tq4Var == null) {
                    tq4Var = new tq4(-3);
                }
                ((o17) this.b).N(tq4Var);
                return;
            case 1:
                tq4 tq4Var2 = (tq4) obj;
                synchronized (uq4.c) {
                    lra lraVar = uq4.d;
                    ArrayList arrayList = (ArrayList) lraVar.get((String) this.b);
                    if (arrayList != null) {
                        lraVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((mv2) arrayList.get(i)).accept(tq4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((aj0) ((bh0) this.b).b).f((fj0) obj, arrayList2);
                return;
            default:
                ((kv2) this.b).d((fj0) obj);
                return;
        }
    }

    public sq4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

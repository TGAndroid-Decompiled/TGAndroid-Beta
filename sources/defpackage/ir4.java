package defpackage;

import java.util.ArrayList;
public final class ir4 implements vv2 {
    public final byte a;
    public final Object b;

    public ir4(sv2 sv2Var, tv2 tv2Var) {
        this.a = (byte) 3;
        this.b = tv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                jr4 jr4Var = (jr4) obj;
                if (jr4Var == null) {
                    jr4Var = new jr4(-3);
                }
                ((i37) this.b).M(jr4Var);
                return;
            case 1:
                jr4 jr4Var2 = (jr4) obj;
                synchronized (kr4.c) {
                    hua huaVar = kr4.d;
                    ArrayList arrayList = (ArrayList) huaVar.get((String) this.b);
                    if (arrayList != null) {
                        huaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((vv2) arrayList.get(i)).accept(jr4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((kj0) ((lh0) this.b).b).b((pj0) obj, arrayList2);
                return;
            default:
                ((tv2) this.b).e((pj0) obj);
                return;
        }
    }

    public ir4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

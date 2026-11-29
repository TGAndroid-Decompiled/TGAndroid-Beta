package defpackage;

import java.util.ArrayList;
public final class bp4 implements uu2 {
    public final byte a;
    public final Object b;

    public bp4(ru2 ru2Var, su2 su2Var) {
        this.a = (byte) 3;
        this.b = su2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                cp4 cp4Var = (cp4) obj;
                if (cp4Var == null) {
                    cp4Var = new cp4(-3);
                }
                ((si2) this.b).O(cp4Var);
                return;
            case 1:
                cp4 cp4Var2 = (cp4) obj;
                synchronized (dp4.c) {
                    poa poaVar = dp4.d;
                    ArrayList arrayList = (ArrayList) poaVar.get((String) this.b);
                    if (arrayList != null) {
                        poaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((uu2) arrayList.get(i)).accept(cp4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((cj0) ((zg0) this.b).b).b((gj0) obj, arrayList2);
                return;
            default:
                ((su2) this.b).d((gj0) obj);
                return;
        }
    }

    public bp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

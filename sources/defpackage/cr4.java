package defpackage;

import java.util.ArrayList;
public final class cr4 implements pv2 {
    public final byte a;
    public final Object b;

    public cr4(mv2 mv2Var, nv2 nv2Var) {
        this.a = (byte) 3;
        this.b = nv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                dr4 dr4Var = (dr4) obj;
                if (dr4Var == null) {
                    dr4Var = new dr4(-3);
                }
                ((e27) this.b).M(dr4Var);
                return;
            case 1:
                dr4 dr4Var2 = (dr4) obj;
                synchronized (er4.c) {
                    kta ktaVar = er4.d;
                    ArrayList arrayList = (ArrayList) ktaVar.get((String) this.b);
                    if (arrayList != null) {
                        ktaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((pv2) arrayList.get(i)).accept(dr4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((fj0) ((wh0) this.b).b).g((kj0) obj, arrayList2);
                return;
            default:
                ((nv2) this.b).e((kj0) obj);
                return;
        }
    }

    public cr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

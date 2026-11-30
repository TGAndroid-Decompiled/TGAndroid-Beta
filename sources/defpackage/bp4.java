package defpackage;

import java.util.ArrayList;
public final class bp4 implements yt2 {
    public final byte a;
    public final Object b;

    public bp4(vt2 vt2Var, wt2 wt2Var) {
        this.a = (byte) 3;
        this.b = wt2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                cp4 cp4Var = (cp4) obj;
                if (cp4Var == null) {
                    cp4Var = new cp4(-3);
                }
                ((vz6) this.b).F(cp4Var);
                return;
            case 1:
                cp4 cp4Var2 = (cp4) obj;
                synchronized (dp4.c) {
                    npa npaVar = dp4.d;
                    ArrayList arrayList = (ArrayList) npaVar.get((String) this.b);
                    if (arrayList != null) {
                        npaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((yt2) arrayList.get(i)).accept(cp4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((ci0) ((tg0) this.b).b).c((gi0) obj, arrayList2);
                return;
            default:
                ((wt2) this.b).d((gi0) obj);
                return;
        }
    }

    public bp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

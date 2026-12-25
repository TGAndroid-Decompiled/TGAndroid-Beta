package defpackage;

import java.util.ArrayList;
public final class uw4 implements my2 {
    public final byte a;
    public final Object b;

    public uw4(jy2 jy2Var, ky2 ky2Var) {
        this.a = (byte) 3;
        this.b = ky2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                vw4 vw4Var = (vw4) obj;
                if (vw4Var == null) {
                    vw4Var = new vw4(-3);
                }
                ((la7) this.b).J(vw4Var);
                return;
            case 1:
                vw4 vw4Var2 = (vw4) obj;
                synchronized (ww4.c) {
                    f4b f4bVar = ww4.d;
                    ArrayList arrayList = (ArrayList) f4bVar.get((String) this.b);
                    if (arrayList != null) {
                        f4bVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((my2) arrayList.get(i)).accept(vw4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((xk0) ((wg0) this.b).b).b((bl0) obj, arrayList2);
                return;
            default:
                ((ky2) this.b).d((bl0) obj);
                return;
        }
    }

    public uw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

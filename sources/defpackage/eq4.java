package defpackage;

import java.util.ArrayList;
public final class eq4 implements au2 {
    public final byte a;
    public final Object b;

    public eq4(xt2 xt2Var, yt2 yt2Var) {
        this.a = (byte) 3;
        this.b = yt2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                fq4 fq4Var = (fq4) obj;
                if (fq4Var == null) {
                    fq4Var = new fq4(-3);
                }
                ((e17) this.b).v(fq4Var);
                return;
            case 1:
                fq4 fq4Var2 = (fq4) obj;
                synchronized (gq4.c) {
                    zoa zoaVar = gq4.d;
                    ArrayList arrayList = (ArrayList) zoaVar.get((String) this.b);
                    if (arrayList != null) {
                        zoaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((au2) arrayList.get(i)).accept(fq4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((vj0) ((uf0) this.b).b).d((zj0) obj, arrayList2);
                return;
            default:
                ((yt2) this.b).b((zj0) obj);
                return;
        }
    }

    public eq4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

package defpackage;

import java.util.ArrayList;
public final class ar4 implements lv2 {
    public final byte a;
    public final Object b;

    public ar4(iv2 iv2Var, jv2 jv2Var) {
        this.a = (byte) 3;
        this.b = jv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                br4 br4Var = (br4) obj;
                if (br4Var == null) {
                    br4Var = new br4(-3);
                }
                ((y17) this.b).O(br4Var);
                return;
            case 1:
                br4 br4Var2 = (br4) obj;
                synchronized (cr4.c) {
                    xsa xsaVar = cr4.d;
                    ArrayList arrayList = (ArrayList) xsaVar.get((String) this.b);
                    if (arrayList != null) {
                        xsaVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((lv2) arrayList.get(i)).accept(br4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((aj0) ((bh0) this.b).b).b((fj0) obj, arrayList2);
                return;
            default:
                ((jv2) this.b).d((fj0) obj);
                return;
        }
    }

    public ar4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

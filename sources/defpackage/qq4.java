package defpackage;

import java.util.ArrayList;
public final class qq4 implements lv2 {
    public final byte a;
    public final Object b;

    public qq4(iv2 iv2Var, jv2 jv2Var) {
        this.a = (byte) 3;
        this.b = jv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                rq4 rq4Var = (rq4) obj;
                if (rq4Var == null) {
                    rq4Var = new rq4(-3);
                }
                ((m17) this.b).N(rq4Var);
                return;
            case 1:
                rq4 rq4Var2 = (rq4) obj;
                synchronized (sq4.c) {
                    kra kraVar = sq4.d;
                    ArrayList arrayList = (ArrayList) kraVar.get((String) this.b);
                    if (arrayList != null) {
                        kraVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((lv2) arrayList.get(i)).accept(rq4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((zi0) ((ah0) this.b).b).f((ej0) obj, arrayList2);
                return;
            default:
                ((jv2) this.b).d((ej0) obj);
                return;
        }
    }

    public qq4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

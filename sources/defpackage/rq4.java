package defpackage;

import java.util.ArrayList;
public final class rq4 implements lv2 {
    public final byte a;
    public final Object b;

    public rq4(iv2 iv2Var, jv2 jv2Var) {
        this.a = (byte) 3;
        this.b = jv2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                sq4 sq4Var = (sq4) obj;
                if (sq4Var == null) {
                    sq4Var = new sq4(-3);
                }
                ((n17) this.b).N(sq4Var);
                return;
            case 1:
                sq4 sq4Var2 = (sq4) obj;
                synchronized (tq4.c) {
                    lra lraVar = tq4.d;
                    ArrayList arrayList = (ArrayList) lraVar.get((String) this.b);
                    if (arrayList != null) {
                        lraVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((lv2) arrayList.get(i)).accept(sq4Var2);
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

    public rq4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

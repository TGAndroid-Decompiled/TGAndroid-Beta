package defpackage;

import java.util.ArrayList;
public final class qw4 implements gy2 {
    public final byte a;
    public final Object b;

    public qw4(dy2 dy2Var, ey2 ey2Var) {
        this.a = (byte) 3;
        this.b = ey2Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                rw4 rw4Var = (rw4) obj;
                if (rw4Var == null) {
                    rw4Var = new rw4(-3);
                }
                ((sa7) this.b).C(rw4Var);
                return;
            case 1:
                rw4 rw4Var2 = (rw4) obj;
                synchronized (sw4.c) {
                    x4b x4bVar = sw4.d;
                    ArrayList arrayList = (ArrayList) x4bVar.get((String) this.b);
                    if (arrayList != null) {
                        x4bVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((gy2) arrayList.get(i)).accept(rw4Var2);
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((uk0) ((tg0) this.b).b).b((yk0) obj, arrayList2);
                return;
            default:
                ((ey2) this.b).e((yk0) obj);
                return;
        }
    }

    public qw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

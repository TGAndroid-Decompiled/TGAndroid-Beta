package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class kcb extends v81 {
    @Override
    public final void e(int i, Object obj, nbf nbfVar) {
        cn7.c0(i).a.b(new n19(i, (Integer) obj, (e) nbfVar, (byte) 19));
    }

    @Override
    public final void f(int i, Object obj, long j, u81 u81Var) {
        TLMethod<?> tLMethod;
        Integer num = (Integer) obj;
        if (num.intValue() == 1) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.hash = (int) j;
            tLMethod = tLMethod2;
        } else if (num.intValue() == 2) {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.hash = (int) j;
            tLMethod = tLMethod3;
        } else if (num.intValue() == 3) {
            ?? tLMethod4 = new TLMethod();
            tLMethod4.hash = (int) j;
            tLMethod = tLMethod4;
        } else {
            ?? tLMethod5 = new TLMethod();
            tLMethod5.hash = (int) j;
            tLMethod = tLMethod5;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ij7(u81Var, (byte) 2));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        cn7.c0(i).a.b(new n19(i, (ied) obj2, (Integer) obj, (byte) 20));
    }
}

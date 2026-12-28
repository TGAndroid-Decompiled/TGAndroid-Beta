package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class rab extends u81 {
    @Override
    public final void e(int i, Object obj, w7f w7fVar) {
        xl7.b0(i).a.b(new wz8(i, (Integer) obj, (e) w7fVar, (byte) 21));
    }

    @Override
    public final void f(int i, Object obj, long j, t81 t81Var) {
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
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new di7(t81Var, (byte) 2));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        xl7.b0(i).a.b(new wz8(i, (obd) obj2, (Integer) obj, (byte) 22));
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class k5b extends j81 {
    public final byte e;

    public k5b(byte b) {
        this.e = b;
    }

    @Override
    public final void e(int i, Object obj, rjf rjfVar) {
        switch (this.e) {
            case 0:
                wi7.c0(i).a.b(new lw8(i, (Integer) obj, (e) rjfVar, (byte) 19));
                return;
            default:
                super.e(i, obj, rjfVar);
                return;
        }
    }

    @Override
    public final void f(int i, Object obj, long j, i81 i81Var) {
        TLMethod<?> tLMethod;
        switch (this.e) {
            case 0:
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
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new cf7(i81Var, (byte) 2));
                return;
            default:
                ?? tLMethod6 = new TLMethod();
                tLMethod6.emoticon = (String) obj;
                tLMethod6.hash = j;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod6, new cf7(i81Var, (byte) 3));
                return;
        }
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                wi7.c0(i).a.b(new lw8(i, (pmd) obj2, (Integer) obj, (byte) 20));
                return;
            default:
                return;
        }
    }
}

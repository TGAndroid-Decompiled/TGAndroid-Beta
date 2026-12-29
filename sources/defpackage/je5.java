package defpackage;

import org.telegram.tgnet.TLRPC;
public final class je5 implements nbf {
    public final byte a;
    public final og5 b;

    public je5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        og5 og5Var = this.b;
        y1d y1dVar = (y1d) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (y1dVar != null) {
                    mk7.w1(og5Var.m1.a).d4(y1dVar, false);
                } else {
                    og5Var.getClass();
                }
                nm.h3(new ce5(og5Var, (byte) 10));
                return;
            default:
                if (y1dVar != null) {
                    mk7.w1(og5Var.m1.a).d4(y1dVar, false);
                    return;
                }
                return;
        }
    }
}

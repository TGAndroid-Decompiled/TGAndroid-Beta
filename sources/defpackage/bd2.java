package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bd2 implements RequestDelegate {
    public final byte a;
    public final jd2 b;

    public bd2(jd2 jd2Var, byte b) {
        this.a = b;
        this.b = jd2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new jr1(jd2Var, tL_error, tLObject, (byte) 14));
                return;
            case 1:
                cn.g3(new dd2(jd2Var, (byte) 2));
                return;
            default:
                jd2Var.getClass();
                cn.g3(new dd2(jd2Var, (byte) 3));
                return;
        }
    }
}

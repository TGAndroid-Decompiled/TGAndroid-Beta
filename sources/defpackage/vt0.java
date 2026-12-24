package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class vt0 implements vpc {
    public final byte a;
    public final fu0 b;

    public vt0(fu0 fu0Var, byte b) {
        this.a = b;
        this.b = fu0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.q0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                jmc jmcVar = (jmc) obj2;
                this.b.p0((ArrayList) obj);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mv0 implements vwc {
    public final byte a;
    public final vv0 b;

    public mv0(vv0 vv0Var, byte b) {
        this.a = b;
        this.b = vv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                jtc jtcVar = (jtc) obj2;
                this.b.w0((ArrayList) obj);
                return;
        }
    }
}

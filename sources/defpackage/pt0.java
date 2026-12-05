package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pt0 implements yjc {
    public final byte a;
    public final zt0 b;

    public pt0(zt0 zt0Var, byte b) {
        this.a = b;
        this.b = zt0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.p0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                ahc ahcVar = (ahc) obj2;
                this.b.o0((ArrayList) obj);
                return;
        }
    }
}

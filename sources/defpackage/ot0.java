package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ot0 implements jic {
    public final byte a;
    public final yt0 b;

    public ot0(yt0 yt0Var, byte b) {
        this.a = b;
        this.b = yt0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.p0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                lfc lfcVar = (lfc) obj2;
                this.b.o0((ArrayList) obj);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ut0 implements fkc {
    public final byte a;
    public final eu0 b;

    public ut0(eu0 eu0Var, byte b) {
        this.a = b;
        this.b = eu0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.p0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                hhc hhcVar = (hhc) obj2;
                this.b.o0((ArrayList) obj);
                return;
        }
    }
}

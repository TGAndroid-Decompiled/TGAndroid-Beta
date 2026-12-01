package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ct0 implements ihc {
    public final byte a;
    public final mt0 b;

    public ct0(mt0 mt0Var, byte b) {
        this.a = b;
        this.b = mt0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.o0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                lec lecVar = (lec) obj2;
                this.b.n0((ArrayList) obj);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class nu0 implements rvc {
    public final byte a;
    public final xu0 b;

    public nu0(xu0 xu0Var, byte b) {
        this.a = b;
        this.b = xu0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.w0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                ksc kscVar = (ksc) obj2;
                this.b.v0((ArrayList) obj);
                return;
        }
    }
}

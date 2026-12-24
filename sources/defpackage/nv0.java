package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class nv0 implements dyc {
    public final byte a;
    public final wv0 b;

    public nv0(wv0 wv0Var, byte b) {
        this.a = b;
        this.b = wv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                suc sucVar = (suc) obj2;
                this.b.w0((ArrayList) obj);
                return;
        }
    }
}

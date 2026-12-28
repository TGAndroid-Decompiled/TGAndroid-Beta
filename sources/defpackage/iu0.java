package defpackage;

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;
public final class iu0 implements w7f {
    public final byte a;
    public final ru0 b;

    public iu0(ru0 ru0Var, byte b) {
        this.a = b;
        this.b = ru0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (w2c) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                o4f o4fVar = (o4f) obj2;
                this.b.w0((ArrayList) obj);
                return;
        }
    }
}

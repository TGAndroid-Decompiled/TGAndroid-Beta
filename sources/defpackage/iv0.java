package defpackage;

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;
public final class iv0 implements jhe {
    public final byte a;
    public final rv0 b;

    public iv0(rv0 rv0Var, byte b) {
        this.a = b;
        this.b = rv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (b4c) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                wde wdeVar = (wde) obj2;
                this.b.w0((ArrayList) obj);
                return;
        }
    }
}

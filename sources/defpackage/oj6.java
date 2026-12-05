package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class oj6 extends ql2 {
    public final byte h;
    public final Object n;

    public oj6(byte b, Context context, Object obj) {
        super(context);
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void a() {
        byte b = this.h;
        Object obj = this.n;
        switch (b) {
            case 0:
                ((qj6) obj).h(null);
                return;
            case 1:
                ((ik6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new ob7(this, (byte) 28), 260L);
                    return;
                } else {
                    passcodeActivity.u0();
                    return;
                }
            default:
                ((efc) obj).H0();
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class tj6 extends vl2 {
    public final byte h;
    public final Object n;

    public tj6(byte b, Context context, Object obj) {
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
                ((vj6) obj).h(null);
                return;
            case 1:
                ((nk6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new ub7(this, (byte) 29), 260L);
                    return;
                } else {
                    passcodeActivity.u0();
                    return;
                }
            default:
                ((lfc) obj).H0();
                return;
        }
    }
}

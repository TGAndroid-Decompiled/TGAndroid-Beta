package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class dj6 extends ql2 {
    public final byte h;
    public final Object n;

    public dj6(byte b, Context context, Object obj) {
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
                ((fj6) obj).h(null);
                return;
            case 1:
                ((xj6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new of7(this, (byte) 24), 260L);
                    return;
                } else {
                    passcodeActivity.u0();
                    return;
                }
            default:
                ((pdc) obj).H0();
                return;
        }
    }
}

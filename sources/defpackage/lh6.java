package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class lh6 extends kk2 {
    public final byte h;
    public final Object n;

    public lh6(byte b, Context context, Object obj) {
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
                ((nh6) obj).h(null);
                return;
            case 1:
                ((fi6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new qg7(this, (byte) 21), 260L);
                    return;
                } else {
                    passcodeActivity.t0();
                    return;
                }
            default:
                ((nbc) obj).G0();
                return;
        }
    }
}

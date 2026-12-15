package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class tl6 extends lm2 {
    public final byte h;
    public final Object n;

    public tl6(byte b, Context context, Object obj) {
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
                ((vl6) obj).h(null);
                return;
            case 1:
                ((om6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new e38(this, (byte) 3), 260L);
                    return;
                } else {
                    passcodeActivity.v0();
                    return;
                }
            default:
                ((mhc) obj).D0();
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class gg6 extends jk2 {
    public final byte h;
    public final Object n;

    public gg6(byte b, Context context, Object obj) {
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
                ((ig6) obj).h(null);
                return;
            case 1:
                ((ah6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new vi7(this, (byte) 20), 260L);
                    return;
                } else {
                    passcodeActivity.s0();
                    return;
                }
            default:
                ((gac) obj).G0();
                return;
        }
    }
}

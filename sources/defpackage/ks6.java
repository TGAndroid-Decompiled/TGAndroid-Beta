package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class ks6 extends po2 {
    public final byte h;
    public final Object n;

    public ks6(byte b, Context context, Object obj) {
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
                ((ns6) obj).h(null);
                return;
            case 1:
                ((ft6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.I) {
                    postDelayed(new p18(this, (byte) 13), 260L);
                    return;
                } else {
                    passcodeActivity.C0();
                    return;
                }
            default:
                ((lrc) obj).K0();
                return;
        }
    }
}

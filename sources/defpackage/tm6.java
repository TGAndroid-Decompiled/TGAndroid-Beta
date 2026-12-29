package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class tm6 extends vl2 {
    public final byte h;
    public final Object n;

    public tm6(byte b, Context context, Object obj) {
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
                ((vm6) obj).h(null);
                return;
            case 1:
                ((pn6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.I) {
                    postDelayed(new kv7(this, (byte) 15), 260L);
                    return;
                } else {
                    passcodeActivity.C0();
                    return;
                }
            default:
                ((i6f) obj).K0();
                return;
        }
    }
}

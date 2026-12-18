package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class dr6 extends on2 {
    public final byte h;
    public final Object n;

    public dr6(byte b, Context context, Object obj) {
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
                ((fr6) obj).h(null);
                return;
            case 1:
                ((yr6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.I) {
                    postDelayed(new p88(this, (byte) 5), 260L);
                    return;
                } else {
                    passcodeActivity.C0();
                    return;
                }
            default:
                ((mqc) obj).K0();
                return;
        }
    }
}

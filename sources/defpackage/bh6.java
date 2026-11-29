package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class bh6 extends il2 {
    public final byte h;
    public final Object n;

    public bh6(byte b, Context context, Object obj) {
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
                ((dh6) obj).h(null);
                return;
            case 1:
                ((wh6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new c97(this, (byte) 22), 260L);
                    return;
                } else {
                    passcodeActivity.u0();
                    return;
                }
            default:
                ((rac) obj).H0();
                return;
        }
    }
}

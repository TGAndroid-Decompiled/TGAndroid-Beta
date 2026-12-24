package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class ms6 extends ro2 {
    public final byte h;
    public final Object n;

    public ms6(byte b, Context context, Object obj) {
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
                ((ps6) obj).h(null);
                return;
            case 1:
                ((it6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.I) {
                    postDelayed(new x28(this, (byte) 11), 260L);
                    return;
                } else {
                    passcodeActivity.C0();
                    return;
                }
            default:
                ((usc) obj).K0();
                return;
        }
    }
}

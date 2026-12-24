package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class lm6 extends lm2 {
    public final byte h;
    public final Object n;

    public lm6(byte b, Context context, Object obj) {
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
                ((nm6) obj).h(null);
                return;
            case 1:
                ((gn6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new a58(this, (byte) 3), 260L);
                    return;
                } else {
                    passcodeActivity.v0();
                    return;
                }
            default:
                ((lkc) obj).D0();
                return;
        }
    }
}

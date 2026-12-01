package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class ii6 extends dl2 {
    public final byte h;
    public final Object n;

    public ii6(byte b, Context context, Object obj) {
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
                ((ki6) obj).h(null);
                return;
            case 1:
                ((cj6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new ja7(this, (byte) 25), 260L);
                    return;
                } else {
                    passcodeActivity.u0();
                    return;
                }
            default:
                ((ucc) obj).H0();
                return;
        }
    }
}

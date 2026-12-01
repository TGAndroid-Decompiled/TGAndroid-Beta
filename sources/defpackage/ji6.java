package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class ji6 extends dl2 {
    public final byte h;
    public final Object n;

    public ji6(byte b, Context context, Object obj) {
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
                ((li6) obj).h(null);
                return;
            case 1:
                ((dj6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new gg7(this, (byte) 22), 260L);
                    return;
                } else {
                    passcodeActivity.t0();
                    return;
                }
            default:
                ((scc) obj).G0();
                return;
        }
    }
}

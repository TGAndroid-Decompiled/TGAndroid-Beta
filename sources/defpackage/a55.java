package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class a55 implements Runnable {
    public final byte a;
    public final e b;
    public final TwoStepVerificationActivity c;

    public a55(e eVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                ?? obj = new Object();
                obj.a = true;
                eVar.showAsSheet(twoStepVerificationActivity, obj);
                return;
        }
    }
}

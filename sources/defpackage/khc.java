package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class khc implements Runnable {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public khc(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.E0();
                return;
            default:
                if (!twoStepVerificationActivity.isFinishing() && !twoStepVerificationActivity.y && (editTextBoldCursor = twoStepVerificationActivity.r) != null && twoStepVerificationActivity.R >= 0) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(twoStepVerificationActivity.r);
                    return;
                }
                return;
        }
    }
}

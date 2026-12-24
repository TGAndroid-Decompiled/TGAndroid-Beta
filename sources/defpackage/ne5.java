package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ne5 extends PasscodeActivity {
    public final boolean[] a0;
    public final kyc b0;

    public ne5(boolean[] zArr, kyc kycVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = kycVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.a0[0]) {
            this.b0.a("PASSCODE_FAILED");
        }
    }
}

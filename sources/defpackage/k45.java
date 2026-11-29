package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class k45 extends PasscodeActivity {
    public final boolean[] X;
    public final rfc Y;

    public k45(boolean[] zArr, rfc rfcVar) {
        super(3);
        this.X = zArr;
        this.Y = rfcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

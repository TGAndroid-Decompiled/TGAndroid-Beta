package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class a65 extends PasscodeActivity {
    public final boolean[] X;
    public final pic Y;

    public a65(boolean[] zArr, pic picVar) {
        super(3);
        this.X = zArr;
        this.Y = picVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

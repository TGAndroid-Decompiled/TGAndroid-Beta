package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class h55 extends PasscodeActivity {
    public final boolean[] X;
    public final shc Y;

    public h55(boolean[] zArr, shc shcVar) {
        super(3);
        this.X = zArr;
        this.Y = shcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

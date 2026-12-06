package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class q65 extends PasscodeActivity {
    public final boolean[] X;
    public final mkc Y;

    public q65(boolean[] zArr, mkc mkcVar) {
        super(3);
        this.X = zArr;
        this.Y = mkcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

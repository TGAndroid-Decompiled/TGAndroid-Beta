package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class n85 extends PasscodeActivity {
    public final boolean[] X;
    public final xmc Y;

    public n85(boolean[] zArr, xmc xmcVar) {
        super(3);
        this.X = zArr;
        this.Y = xmcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

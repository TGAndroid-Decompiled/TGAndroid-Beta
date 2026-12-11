package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class v75 extends PasscodeActivity {
    public final boolean[] X;
    public final xkc Y;

    public v75(boolean[] zArr, xkc xkcVar) {
        super(3);
        this.X = zArr;
        this.Y = xkcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

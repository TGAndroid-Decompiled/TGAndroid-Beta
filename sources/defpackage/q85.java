package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class q85 extends PasscodeActivity {
    public final boolean[] X;
    public final cnc Y;

    public q85(boolean[] zArr, cnc cncVar) {
        super(3);
        this.X = zArr;
        this.Y = cncVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

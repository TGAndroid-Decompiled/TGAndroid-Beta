package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class k65 extends PasscodeActivity {
    public final boolean[] X;
    public final fkc Y;

    public k65(boolean[] zArr, fkc fkcVar) {
        super(3);
        this.X = zArr;
        this.Y = fkcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

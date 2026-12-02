package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class b65 extends PasscodeActivity {
    public final boolean[] X;
    public final qic Y;

    public b65(boolean[] zArr, qic qicVar) {
        super(3);
        this.X = zArr;
        this.Y = qicVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

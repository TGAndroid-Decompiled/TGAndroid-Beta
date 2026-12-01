package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class g55 extends PasscodeActivity {
    public final boolean[] X;
    public final vhc Y;

    public g55(boolean[] zArr, vhc vhcVar) {
        super(3);
        this.X = zArr;
        this.Y = vhcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}

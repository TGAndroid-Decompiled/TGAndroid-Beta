package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ed5 extends PasscodeActivity {
    public final boolean[] a0;
    public final yvc b0;

    public ed5(boolean[] zArr, yvc yvcVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = yvcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.a0[0]) {
            this.b0.a("PASSCODE_FAILED");
        }
    }
}

package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ea5 extends PasscodeActivity {
    public final boolean[] a0;
    public final ubf b0;

    public ea5(boolean[] zArr, ubf ubfVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = ubfVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.a0[0]) {
            this.b0.a("PASSCODE_FAILED");
        }
    }
}

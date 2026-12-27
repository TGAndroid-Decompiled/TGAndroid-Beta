package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ge5 extends PasscodeActivity {
    public final boolean[] a0;
    public final qhe b0;

    public ge5(boolean[] zArr, qhe qheVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = qheVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.a0[0]) {
            this.b0.a("PASSCODE_FAILED");
        }
    }
}

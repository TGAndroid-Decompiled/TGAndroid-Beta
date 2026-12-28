package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class da5 extends PasscodeActivity {
    public final boolean[] a0;
    public final d8f b0;

    public da5(boolean[] zArr, d8f d8fVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = d8fVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.a0[0]) {
            this.b0.a("PASSCODE_FAILED");
        }
    }
}

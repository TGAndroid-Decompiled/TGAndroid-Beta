package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class je5 extends PasscodeActivity {
    public final boolean[] a0;
    public final cxc b0;

    public je5(boolean[] zArr, cxc cxcVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = cxcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.a0[0]) {
            this.b0.a("PASSCODE_FAILED");
        }
    }
}

package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class k75 extends PasscodeActivity {
    public final boolean[] a0;
    public final yjf b0;

    public k75(boolean[] zArr, yjf yjfVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = yjfVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.a0[0]) {
            this.b0.a("PASSCODE_FAILED");
        }
    }
}

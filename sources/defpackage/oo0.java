package defpackage;

import android.text.SpannableStringBuilder;
public final class oo0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public oo0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                d51 Y = d51.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                w41 I = r78.h().I(2131623990, on6.M0(2131749470, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

package defpackage;

import android.text.SpannableStringBuilder;
public final class op0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public op0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                d61 Y = d61.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                w51 I = g98.h().I(2131623990, xo6.M0(2131749424, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

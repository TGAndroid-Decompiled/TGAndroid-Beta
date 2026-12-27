package defpackage;

import android.text.SpannableStringBuilder;
public final class kp0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public kp0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                x51 Y = x51.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                q51 I = b98.h().I(2131623990, qo6.M0(2131749427, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

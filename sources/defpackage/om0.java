package defpackage;

import android.text.SpannableStringBuilder;
public final class om0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public om0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                e31 Y = e31.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                w21 I = qu7.h().I(2131623990, sc6.M0(2131749519, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

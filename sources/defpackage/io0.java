package defpackage;

import android.text.SpannableStringBuilder;
public final class io0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public io0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                j41 Y = j41.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                c41 I = uy7.h().I(2131623990, rf6.M0(2131749427, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

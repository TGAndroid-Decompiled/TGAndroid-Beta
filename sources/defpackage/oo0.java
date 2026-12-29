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
                v41 Y = v41.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                o41 I = d38.h().I(2131623990, fj6.M0(2131749427, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

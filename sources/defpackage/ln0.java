package defpackage;

import android.text.SpannableStringBuilder;
public final class ln0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public ln0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                b41 Y = b41.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                t31 I = tx7.h().I(2131623990, pf6.M0(2131749519, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

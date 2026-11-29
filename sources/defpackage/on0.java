package defpackage;

import android.text.SpannableStringBuilder;
public final class on0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public on0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                d41 Y = d41.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                v31 I = av7.h().I(2131623990, nd6.M0(2131749495, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

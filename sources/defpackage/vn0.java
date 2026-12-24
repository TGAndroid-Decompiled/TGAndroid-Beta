package defpackage;

import android.text.SpannableStringBuilder;
public final class vn0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public vn0(SpannableStringBuilder spannableStringBuilder, byte b) {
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
                b41 I = t28.h().I(2131623990, wi6.M0(2131749457, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}

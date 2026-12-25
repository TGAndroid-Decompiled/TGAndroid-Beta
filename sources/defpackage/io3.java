package defpackage;

import android.text.SpannableStringBuilder;
public final class io3 extends ye9 {
    public final byte f0 = 1;
    public final Object g0;

    public io3(gjc gjcVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = gjcVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((dq3) obj).a.getViewOffset();
            default:
                return ((gjc) obj).R.p3;
        }
    }

    public io3(String str, String str2, dq3 dq3Var) {
        super(str, str2);
        this.g0 = dq3Var;
    }
}

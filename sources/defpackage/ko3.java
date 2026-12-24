package defpackage;

import android.text.SpannableStringBuilder;
public final class ko3 extends xf9 {
    public final byte f0 = 0;
    public final Object g0;

    public ko3(qkc qkcVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = qkcVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((fq3) obj).a.getViewOffset();
            default:
                return ((qkc) obj).R.p3;
        }
    }

    public ko3(String str, String str2, fq3 fq3Var) {
        super(str, str2);
        this.g0 = fq3Var;
    }
}

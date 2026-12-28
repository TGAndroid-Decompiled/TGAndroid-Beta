package defpackage;

import android.text.SpannableStringBuilder;
public final class fl3 extends u69 {
    public final byte f0 = 0;
    public final Object g0;

    public fl3(uue uueVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = uueVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((ym3) obj).a.getViewOffset();
            default:
                return ((uue) obj).R.p3;
        }
    }

    public fl3(String str, String str2, ym3 ym3Var) {
        super(str, str2);
        this.g0 = ym3Var;
    }
}

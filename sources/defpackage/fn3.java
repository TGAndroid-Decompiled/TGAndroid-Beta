package defpackage;

import android.text.SpannableStringBuilder;
public final class fn3 extends fe9 {
    public final byte f0 = 0;
    public final Object g0;

    public fn3(lic licVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = licVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((ap3) obj).a.getViewOffset();
            default:
                return ((lic) obj).R.q3;
        }
    }

    public fn3(String str, String str2, ap3 ap3Var) {
        super(str, str2);
        this.g0 = ap3Var;
    }
}

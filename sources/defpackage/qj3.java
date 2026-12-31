package defpackage;

import android.text.SpannableStringBuilder;
public final class qj3 extends e39 {
    public final byte f0 = 0;
    public final Object g0;

    public qj3(l6f l6fVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = l6fVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((il3) obj).a.getViewOffset();
            default:
                return ((l6f) obj).R.p3;
        }
    }

    public qj3(String str, String str2, il3 il3Var) {
        super(str, str2);
        this.g0 = il3Var;
    }
}

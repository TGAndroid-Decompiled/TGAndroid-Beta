package defpackage;

import android.text.SpannableStringBuilder;
public final class cj3 extends z29 {
    public final byte f0 = 0;
    public final Object g0;

    public cj3(y4c y4cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = y4cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((xk3) obj).a.getViewOffset();
            default:
                return ((y4c) obj).O.m3;
        }
    }

    public cj3(String str, String str2, xk3 xk3Var) {
        super(str, str2);
        this.g0 = xk3Var;
    }
}

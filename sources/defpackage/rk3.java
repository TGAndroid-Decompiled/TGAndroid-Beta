package defpackage;

import android.text.SpannableStringBuilder;
public final class rk3 extends h79 {
    public final byte f0 = 0;
    public final Object g0;

    public rk3(s9c s9cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = s9cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((mm3) obj).a.getViewOffset();
            default:
                return ((s9c) obj).O.n3;
        }
    }

    public rk3(String str, String str2, mm3 mm3Var) {
        super(str, str2);
        this.g0 = mm3Var;
    }
}

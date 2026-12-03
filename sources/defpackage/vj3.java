package defpackage;

import android.text.SpannableStringBuilder;
public final class vj3 extends p39 {
    public final byte f0 = 0;
    public final Object g0;

    public vj3(q5c q5cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = q5cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((ql3) obj).a.getViewOffset();
            default:
                return ((q5c) obj).O.m3;
        }
    }

    public vj3(String str, String str2, ql3 ql3Var) {
        super(str, str2);
        this.g0 = ql3Var;
    }
}

package defpackage;

import android.text.SpannableStringBuilder;
public final class ek3 extends g69 {
    public final byte f0 = 0;
    public final Object g0;

    public ek3(z7c z7cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = z7cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((zl3) obj).a.getViewOffset();
            default:
                return ((z7c) obj).O.n3;
        }
    }

    public ek3(String str, String str2, zl3 zl3Var) {
        super(str, str2);
        this.g0 = zl3Var;
    }
}

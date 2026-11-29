package defpackage;

import android.text.SpannableStringBuilder;
public final class ej3 extends u09 {
    public final byte f0 = 0;
    public final Object g0;

    public ej3(u2c u2cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = u2cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((al3) obj).a.getViewOffset();
            default:
                return ((u2c) obj).O.m3;
        }
    }

    public ej3(String str, String str2, al3 al3Var) {
        super(str, str2);
        this.g0 = al3Var;
    }
}

package defpackage;

import android.text.SpannableStringBuilder;
public final class gi3 extends m09 {
    public final byte f0 = 0;
    public final Object g0;

    public gi3(k2c k2cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = k2cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((ck3) obj).a.getViewOffset();
            default:
                return ((k2c) obj).O.m3;
        }
    }

    public gi3(String str, String str2, ck3 ck3Var) {
        super(str, str2);
        this.g0 = ck3Var;
    }
}

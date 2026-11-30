package defpackage;

import android.text.SpannableStringBuilder;
public final class ji3 extends v19 {
    public final byte f0 = 0;
    public final Object g0;

    public ji3(r3c r3cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = r3cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((fk3) obj).a.getViewOffset();
            default:
                return ((r3c) obj).O.m3;
        }
    }

    public ji3(String str, String str2, fk3 fk3Var) {
        super(str, str2);
        this.g0 = fk3Var;
    }
}

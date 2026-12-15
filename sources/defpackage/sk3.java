package defpackage;

import android.text.SpannableStringBuilder;
public final class sk3 extends l79 {
    public final byte f0 = 1;
    public final Object g0;

    public sk3(bac bacVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = bacVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((nm3) obj).a.getViewOffset();
            default:
                return ((bac) obj).O.n3;
        }
    }

    public sk3(String str, String str2, nm3 nm3Var) {
        super(str, str2);
        this.g0 = nm3Var;
    }
}

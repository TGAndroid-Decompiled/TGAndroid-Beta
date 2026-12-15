package defpackage;

import android.text.SpannableStringBuilder;
public final class sk3 extends k79 {
    public final byte f0 = 0;
    public final Object g0;

    public sk3(z9c z9cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = z9cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((nm3) obj).a.getViewOffset();
            default:
                return ((z9c) obj).O.n3;
        }
    }

    public sk3(String str, String str2, nm3 nm3Var) {
        super(str, str2);
        this.g0 = nm3Var;
    }
}

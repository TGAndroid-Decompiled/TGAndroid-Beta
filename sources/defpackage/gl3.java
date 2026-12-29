package defpackage;

import android.text.SpannableStringBuilder;
public final class gl3 extends n89 {
    public final byte f0 = 0;
    public final Object g0;

    public gl3(xxe xxeVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = xxeVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((zm3) obj).a.getViewOffset();
            default:
                return ((xxe) obj).R.p3;
        }
    }

    public gl3(String str, String str2, zm3 zm3Var) {
        super(str, str2);
        this.g0 = zm3Var;
    }
}

package defpackage;

import android.text.SpannableStringBuilder;
public final class do3 extends uf9 {
    public final byte f0 = 0;
    public final Object g0;

    public do3(u3e u3eVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = u3eVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((yp3) obj).a.getViewOffset();
            default:
                return ((u3e) obj).R.p3;
        }
    }

    public do3(String str, String str2, yp3 yp3Var) {
        super(str, str2);
        this.g0 = yp3Var;
    }
}

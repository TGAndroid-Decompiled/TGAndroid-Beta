package defpackage;

import android.text.SpannableStringBuilder;
public final class fk3 extends q69 {
    public final byte f0 = 1;
    public final Object g0;

    public fk3(f8c f8cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = f8cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((am3) obj).a.getViewOffset();
            default:
                return ((f8c) obj).O.n3;
        }
    }

    public fk3(String str, String str2, am3 am3Var) {
        super(str, str2);
        this.g0 = am3Var;
    }
}

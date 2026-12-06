package defpackage;

import android.text.SpannableStringBuilder;
public final class bk3 extends i59 {
    public final byte f0 = 0;
    public final Object g0;

    public bk3(l7c l7cVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = l7cVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((wl3) obj).a.getViewOffset();
            default:
                return ((l7c) obj).O.n3;
        }
    }

    public bk3(String str, String str2, wl3 wl3Var) {
        super(str, str2);
        this.g0 = wl3Var;
    }
}

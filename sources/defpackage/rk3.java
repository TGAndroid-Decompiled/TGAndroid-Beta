package defpackage;

import android.text.SpannableStringBuilder;
public final class rk3 extends h99 {
    public final byte f0 = 0;
    public final Object g0;

    public rk3(scc sccVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(spannableStringBuilder, spannableStringBuilder2);
        this.g0 = sccVar;
    }

    @Override
    public final float d() {
        byte b = this.f0;
        Object obj = this.g0;
        switch (b) {
            case 0:
                return ((nm3) obj).a.getViewOffset();
            default:
                return ((scc) obj).O.m3;
        }
    }

    public rk3(String str, String str2, nm3 nm3Var) {
        super(str, str2);
        this.g0 = nm3Var;
    }
}

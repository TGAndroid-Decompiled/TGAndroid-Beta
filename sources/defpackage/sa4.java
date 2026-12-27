package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class sa4 extends InputFilter.LengthFilter {
    public final ua4 a;

    public sa4(ua4 ua4Var) {
        super(128);
        this.a = ua4Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            an.E3(this.a.a);
            oz0.APP_ERROR.a();
        }
        return filter;
    }
}

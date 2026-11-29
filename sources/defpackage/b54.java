package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class b54 extends InputFilter.LengthFilter {
    public final d54 a;

    public b54(d54 d54Var) {
        super(128);
        this.a = d54Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            hm.z3(this.a.a);
            xx0.APP_ERROR.a();
        }
        return filter;
    }
}

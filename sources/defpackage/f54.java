package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class f54 extends InputFilter.LengthFilter {
    public final h54 a;

    public f54(h54 h54Var) {
        super(128);
        this.a = h54Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            pm.E3(this.a.a);
            dy0.APP_ERROR.a();
        }
        return filter;
    }
}

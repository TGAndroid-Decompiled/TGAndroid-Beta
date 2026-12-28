package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class c74 extends InputFilter.LengthFilter {
    public final e74 a;

    public c74(e74 e74Var) {
        super(128);
        this.a = e74Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            nm.E3(this.a.a);
            oy0.APP_ERROR.a();
        }
        return filter;
    }
}

package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class d74 extends InputFilter.LengthFilter {
    public final f74 a;

    public d74(f74 f74Var) {
        super(128);
        this.a = f74Var;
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

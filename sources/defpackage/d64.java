package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class d64 extends InputFilter.LengthFilter {
    public final f64 a;

    public d64(f64 f64Var) {
        super(128);
        this.a = f64Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            ul.B3(this.a.a);
            by0.APP_ERROR.a();
        }
        return filter;
    }
}

package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class i44 extends InputFilter.LengthFilter {
    public final k44 a;

    public i44(k44 k44Var) {
        super(128);
        this.a = k44Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            hl.A3(this.a.a);
            yw0.APP_ERROR.a();
        }
        return filter;
    }
}

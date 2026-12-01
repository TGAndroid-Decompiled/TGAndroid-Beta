package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class d54 extends InputFilter.LengthFilter {
    public final f54 a;

    public d54(f54 f54Var) {
        super(128);
        this.a = f54Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            gl.A3(this.a.a);
            jx0.APP_ERROR.a();
        }
        return filter;
    }
}

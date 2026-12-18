package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class r94 extends InputFilter.LengthFilter {
    public final t94 a;

    public r94(t94 t94Var) {
        super(128);
        this.a = t94Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            cm.C3(this.a.a);
            uy0.APP_ERROR.a();
        }
        return filter;
    }
}

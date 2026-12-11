package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.math.BigDecimal;
public final class l52 implements InputFilter {
    public final byte a;
    public final Object b;

    public l52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((u52) obj).k0(charSequence, i, i2, spanned, i3, i4);
            case 1:
                pn9 pn9Var = (pn9) obj;
                if (!pn9Var.n2 || pn9Var.j2) {
                    return null;
                }
                on9 on9Var = pn9Var.f2;
                if (on9Var != null && charSequence != null && i2 > i && i3 == i4) {
                    on9Var.G(charSequence.subSequence(i, i2));
                }
                return spanned.subSequence(i3, i4);
            case 2:
                ddb ddbVar = (ddb) obj;
                if (charSequence.length() > 0 && Character.isWhitespace(charSequence.charAt(0))) {
                    if (TextUtils.isEmpty(ddbVar.getText()) || i3 == 0) {
                        return "";
                    }
                    return charSequence;
                }
                return charSequence;
            default:
                p2d p2dVar = (p2d) obj;
                String str = spanned.subSequence(0, i3).toString() + ((Object) charSequence.subSequence(i, i2)) + ((Object) spanned.subSequence(i4, spanned.length()));
                int i5 = 9;
                BigDecimal valueOf = BigDecimal.valueOf(Long.MAX_VALUE, 9);
                if (p2dVar.l0) {
                    BigDecimal k0 = p2dVar.k0();
                    valueOf = valueOf.multiply(k0);
                    i5 = p2d.j0(k0);
                }
                int max = Math.max(str.indexOf(46), str.indexOf(44));
                if (max >= 0 && (str.length() - max) - 1 > i5) {
                    return spanned.subSequence(i3, i4);
                }
                if (p2d.v0(str).compareTo(valueOf) > 0) {
                    return spanned.subSequence(i3, i4);
                }
                if (i == i2) {
                    return null;
                }
                boolean z = false;
                for (int i6 = 0; i6 < str.length(); i6++) {
                    char charAt = str.charAt(i6);
                    if (charAt == '.' || charAt == ',') {
                        if (z) {
                            return spanned.subSequence(i3, i4);
                        }
                        z = true;
                    }
                }
                if (i3 == 0 && (str.startsWith(".") || str.startsWith(","))) {
                    return "0" + ((Object) charSequence.subSequence(i, i2));
                } else if (!str.startsWith("00")) {
                    return null;
                } else {
                    return spanned.subSequence(i3, i4);
                }
        }
    }
}

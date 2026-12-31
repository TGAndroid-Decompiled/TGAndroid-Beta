package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
import java.math.BigDecimal;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class aw1 implements InputFilter {
    public final byte a;

    public aw1(byte b) {
        this.a = b;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        StringBuilder sb = null;
        switch (this.a) {
            case 0:
                float f = ChatActivityEnterView.s9;
                for (int i5 = i; i5 < i2; i5++) {
                    char charAt = charSequence.charAt(i5);
                    if (charAt == '\n' || charAt == '\r') {
                        sb = new StringBuilder(i2 - i);
                        while (i < i2) {
                            char charAt2 = charSequence.charAt(i);
                            if (charAt2 != '\n' && charAt2 != '\r') {
                                sb.append(charAt2);
                            }
                            i++;
                        }
                        return sb;
                    }
                }
                return sb;
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(spanned.subSequence(0, i3).toString());
                sb2.append((Object) charSequence.subSequence(i, i2));
                sb2.append((Object) spanned.subSequence(i4, spanned.length()));
                String sb3 = sb2.toString();
                int max = Math.max(sb3.indexOf(46), sb3.indexOf(44));
                if (max >= 0 && (sb3.length() - max) - 1 > 9) {
                    return spanned.subSequence(i3, i4);
                }
                if (t3g.t0(sb3).compareTo(BigDecimal.valueOf(4611686018427387903L, 9)) > 0) {
                    return spanned.subSequence(i3, i4);
                }
                if (i == i2) {
                    return null;
                }
                boolean z = false;
                for (int i6 = 0; i6 < sb3.length(); i6++) {
                    char charAt3 = sb3.charAt(i6);
                    if (charAt3 == '.' || charAt3 == ',') {
                        if (z) {
                            return spanned.subSequence(i3, i4);
                        }
                        z = true;
                    }
                }
                if (i3 == 0 && (sb3.startsWith(".") || sb3.startsWith(","))) {
                    return "0" + ((Object) charSequence.subSequence(i, i2));
                } else if (!sb3.startsWith("00")) {
                    return null;
                } else {
                    return spanned.subSequence(i3, i4);
                }
        }
    }
}

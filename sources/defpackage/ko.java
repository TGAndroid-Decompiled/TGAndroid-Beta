package defpackage;

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;
public final class ko implements Comparator {
    public final byte a;
    public final Spanned b;

    public ko(Spanned spanned, byte b) {
        this.a = b;
        this.b = spanned;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int spanStart;
        int spanStart2;
        byte b = this.a;
        Spanned spanned = this.b;
        switch (b) {
            case 0:
                return Integer.compare(spanned.getSpanStart((ReplacementSpan) obj), spanned.getSpanStart((ReplacementSpan) obj2));
            case 1:
                spanStart = spanned.getSpanStart((ro2) obj2);
                spanStart2 = spanned.getSpanStart((ro2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((vpd) obj2);
                spanStart2 = spanned.getSpanStart((vpd) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((l1a) obj2);
                spanStart2 = spanned.getSpanStart((l1a) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}

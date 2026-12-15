package defpackage;

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;
public final class kn implements Comparator {
    public final byte a;
    public final Spanned b;

    public kn(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((um2) obj2);
                spanStart2 = spanned.getSpanStart((um2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((owb) obj2);
                spanStart2 = spanned.getSpanStart((owb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((et9) obj2);
                spanStart2 = spanned.getSpanStart((et9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}

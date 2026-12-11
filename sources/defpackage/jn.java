package defpackage;

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;
public final class jn implements Comparator {
    public final byte a;
    public final Spanned b;

    public jn(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((im2) obj2);
                spanStart2 = spanned.getSpanStart((im2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((qub) obj2);
                spanStart2 = spanned.getSpanStart((qub) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((tr9) obj2);
                spanStart2 = spanned.getSpanStart((tr9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}

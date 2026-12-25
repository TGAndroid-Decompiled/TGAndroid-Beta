package defpackage;

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;
public final class mo implements Comparator {
    public final byte a;
    public final Spanned b;

    public mo(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((xo2) obj2);
                spanStart2 = spanned.getSpanStart((xo2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((k5c) obj2);
                spanStart2 = spanned.getSpanStart((k5c) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((r0a) obj2);
                spanStart2 = spanned.getSpanStart((r0a) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}

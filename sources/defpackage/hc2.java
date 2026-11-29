package defpackage;

import android.text.Spanned;
import java.util.Comparator;
public final class hc2 implements Comparator {
    public final byte a;
    public final Spanned b;

    public hc2(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((ql2) obj2);
                spanStart2 = spanned.getSpanStart((ql2) obj);
                break;
            case 1:
                spanStart = spanned.getSpanStart((hpb) obj2);
                spanStart2 = spanned.getSpanStart((hpb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((ym9) obj2);
                spanStart2 = spanned.getSpanStart((ym9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}

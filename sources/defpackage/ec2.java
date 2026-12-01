package defpackage;

import android.text.Spanned;
import java.util.Comparator;
public final class ec2 implements Comparator {
    public final byte a;
    public final Spanned b;

    public ec2(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((ml2) obj2);
                spanStart2 = spanned.getSpanStart((ml2) obj);
                break;
            case 1:
                spanStart = spanned.getSpanStart((jrb) obj2);
                spanStart2 = spanned.getSpanStart((jrb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((yo9) obj2);
                spanStart2 = spanned.getSpanStart((yo9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}

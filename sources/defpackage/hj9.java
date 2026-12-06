package defpackage;

import java.util.Comparator;
import org.telegram.tgnet.tl.TL_stars;
public final class hj9 implements Comparator {
    public final byte a;
    public final pk9 b;

    public hj9(pk9 pk9Var, byte b) {
        this.a = b;
        this.b = pk9Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                gk9 gk9Var = pk9Var.e;
                Integer num = (Integer) gk9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                Integer num2 = (Integer) gk9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                if (num == null) {
                    return 1;
                }
                if (num2 == null) {
                    return -1;
                }
                return num2.intValue() - num.intValue();
            case 1:
                gk9 gk9Var2 = pk9Var.e;
                Integer num3 = (Integer) gk9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                Integer num4 = (Integer) gk9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                if (num3 == null) {
                    return 1;
                }
                if (num4 == null) {
                    return -1;
                }
                return num4.intValue() - num3.intValue();
            default:
                gk9 gk9Var3 = pk9Var.e;
                Integer num5 = (Integer) gk9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                Integer num6 = (Integer) gk9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                if (num5 == null) {
                    return 1;
                }
                if (num6 == null) {
                    return -1;
                }
                return num6.intValue() - num5.intValue();
        }
    }
}

package defpackage;

import java.util.Comparator;
import org.telegram.tgnet.tl.TL_stars;
public final class ph9 implements Comparator {
    public final byte a;
    public final xi9 b;

    public ph9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                oi9 oi9Var = xi9Var.e;
                Integer num = (Integer) oi9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                Integer num2 = (Integer) oi9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                if (num == null) {
                    return 1;
                }
                if (num2 == null) {
                    return -1;
                }
                return num2.intValue() - num.intValue();
            case 1:
                oi9 oi9Var2 = xi9Var.e;
                Integer num3 = (Integer) oi9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                Integer num4 = (Integer) oi9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                if (num3 == null) {
                    return 1;
                }
                if (num4 == null) {
                    return -1;
                }
                return num4.intValue() - num3.intValue();
            default:
                oi9 oi9Var3 = xi9Var.e;
                Integer num5 = (Integer) oi9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                Integer num6 = (Integer) oi9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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

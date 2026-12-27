package defpackage;

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.tl.TL_stars;
public final class g58 implements ToDoubleFunction {
    public final byte a;

    public g58(byte b) {
        this.a = b;
    }

    @Override
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((t9c) obj).rating;
            case 1:
                return ((t9c) obj).rating;
            case 2:
                return ((t9c) obj).rating;
            case 3:
                return iab.V0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return iab.V0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return iab.V0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((lme) obj).a;
        }
    }
}

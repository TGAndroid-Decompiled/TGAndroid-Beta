package defpackage;

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class tt7 implements ToDoubleFunction {
    public final byte a;

    public tt7(byte b) {
        this.a = b;
    }

    @Override
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 1:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 2:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 3:
                return fwa.U0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return fwa.U0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return fwa.U0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((ilc) obj).a;
        }
    }
}

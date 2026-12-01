package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class ig0 implements hhc {
    public final byte a;
    public final Object b;

    public ig0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((j22) obj).n0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).w());
            case 3:
                return ((xq5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((fv3) obj).w());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((uv9) obj).K;
            default:
                return ((tza) obj).j();
        }
    }
}

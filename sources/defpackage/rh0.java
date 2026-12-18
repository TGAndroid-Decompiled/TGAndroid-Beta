package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class rh0 implements qvc {
    public final byte a;
    public final Object b;

    public rh0(Object obj, byte b) {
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
                return ((d42) obj).m0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((ez5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((lz3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            default:
                return ((r7a) obj).N;
        }
    }
}

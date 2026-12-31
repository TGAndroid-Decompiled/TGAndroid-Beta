package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class qh0 implements qjf {
    public final byte a;
    public final Object b;

    public qh0(Object obj, byte b) {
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
                return ((s12) obj).m0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((gr5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((xv3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((ev9) obj).N;
            default:
                return ((wzf) obj).Q0();
        }
    }
}

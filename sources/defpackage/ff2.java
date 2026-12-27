package defpackage;

import android.view.View;
import java.util.Iterator;
public final class ff2 implements xn {
    public final byte a;
    public final Object b;

    public ff2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wf2) obj).z2();
                return;
            case 1:
                Iterator it = ((el5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                zia ziaVar = (zia) obj;
                if (!tu5.b && ziaVar.getParent() != null) {
                    ((View) ziaVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

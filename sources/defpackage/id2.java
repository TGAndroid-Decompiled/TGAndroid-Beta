package defpackage;

import android.view.View;
import java.util.Iterator;
public final class id2 implements ym {
    public final byte a;
    public final Object b;

    public id2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yd2) obj).y2();
                return;
            case 1:
                Iterator it = ((yf5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                sba sbaVar = (sba) obj;
                if (!op5.b && sbaVar.getParent() != null) {
                    ((View) sbaVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

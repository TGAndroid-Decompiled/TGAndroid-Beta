package defpackage;

import android.view.View;
import java.util.Iterator;
public final class qb2 implements mn {
    public final byte a;
    public final Object b;

    public qb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hc2) obj).B2();
                return;
            case 1:
                Iterator it = ((gd5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                z4a z4aVar = (z4a) obj;
                if (!cm5.b && z4aVar.getParent() != null) {
                    ((View) z4aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import java.util.Iterator;
public final class gd2 implements ym {
    public final byte a;
    public final Object b;

    public gd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd2) obj).q2();
                return;
            case 1:
                Iterator it = ((me5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                u8a u8aVar = (u8a) obj;
                if (!eo5.b && u8aVar.getParent() != null) {
                    ((View) u8aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

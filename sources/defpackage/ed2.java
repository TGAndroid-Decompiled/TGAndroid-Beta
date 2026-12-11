package defpackage;

import android.view.View;
import java.util.Iterator;
public final class ed2 implements xm {
    public final byte a;
    public final Object b;

    public ed2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((td2) obj).t2();
                return;
            case 1:
                Iterator it = ((me5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                n8a n8aVar = (n8a) obj;
                if (!do5.b && n8aVar.getParent() != null) {
                    ((View) n8aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

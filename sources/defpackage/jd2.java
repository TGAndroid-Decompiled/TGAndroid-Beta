package defpackage;

import android.view.View;
import java.util.Iterator;
public final class jd2 implements ym {
    public final byte a;
    public final Object b;

    public jd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yd2) obj).s2();
                return;
            case 1:
                Iterator it = ((jf5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                u9a u9aVar = (u9a) obj;
                if (!ap5.b && u9aVar.getParent() != null) {
                    ((View) u9aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

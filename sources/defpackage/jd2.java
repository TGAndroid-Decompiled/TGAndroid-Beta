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
                ((yd2) obj).r2();
                return;
            case 1:
                Iterator it = ((hf5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                r9a r9aVar = (r9a) obj;
                if (!yo5.b && r9aVar.getParent() != null) {
                    ((View) r9aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

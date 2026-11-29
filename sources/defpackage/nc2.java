package defpackage;

import android.view.View;
import java.util.Iterator;
public final class nc2 implements en {
    public final byte a;
    public final Object b;

    public nc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bd2) obj).r2();
                return;
            case 1:
                Iterator it = ((sa5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                p3a p3aVar = (p3a) obj;
                if (!lk5.b && p3aVar.getParent() != null) {
                    ((View) p3aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

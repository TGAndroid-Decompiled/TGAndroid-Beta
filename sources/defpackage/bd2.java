package defpackage;

import android.view.View;
import java.util.Iterator;
public final class bd2 implements rm {
    public final byte a;
    public final Object b;

    public bd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qd2) obj).q2();
                return;
            case 1:
                Iterator it = ((id5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                a8a a8aVar = (a8a) obj;
                if (!an5.b && a8aVar.getParent() != null) {
                    ((View) a8aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

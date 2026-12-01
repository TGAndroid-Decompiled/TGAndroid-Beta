package defpackage;

import android.view.View;
import java.util.Iterator;
public final class kc2 implements dm {
    public final byte a;
    public final Object b;

    public kc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yc2) obj).r2();
                return;
            case 1:
                Iterator it = ((yb5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                n5a n5aVar = (n5a) obj;
                if (!rl5.b && n5aVar.getParent() != null) {
                    ((View) n5aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

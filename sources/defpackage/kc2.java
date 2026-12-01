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
                q5a q5aVar = (q5a) obj;
                if (!sl5.b && q5aVar.getParent() != null) {
                    ((View) q5aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

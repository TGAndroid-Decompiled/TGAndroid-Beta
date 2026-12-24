package defpackage;

import android.view.View;
import java.util.Iterator;
public final class nf2 implements zn {
    public final byte a;
    public final Object b;

    public nf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((eg2) obj).y2();
                return;
            case 1:
                Iterator it = ((nl5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                hja hjaVar = (hja) obj;
                if (!cv5.b && hjaVar.getParent() != null) {
                    ((View) hjaVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

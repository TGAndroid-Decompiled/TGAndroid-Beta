package defpackage;

import android.view.View;
import java.util.Iterator;
public final class rb2 implements em {
    public final byte a;
    public final Object b;

    public rb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fc2) obj).r2();
                return;
            case 1:
                Iterator it = ((ab5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                o4a o4aVar = (o4a) obj;
                if (!uk5.b && o4aVar.getParent() != null) {
                    ((View) o4aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

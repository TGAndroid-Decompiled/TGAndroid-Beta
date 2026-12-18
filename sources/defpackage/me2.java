package defpackage;

import android.view.View;
import java.util.Iterator;
public final class me2 implements zm {
    public final byte a;
    public final Object b;

    public me2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bf2) obj).t2();
                return;
            case 1:
                Iterator it = ((gk5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                rha rhaVar = (rha) obj;
                if (!vt5.b && rhaVar.getParent() != null) {
                    ((View) rhaVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

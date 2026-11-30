package defpackage;

import android.view.View;
import java.util.Iterator;
public final class qb2 implements dm {
    public final byte a;
    public final Object b;

    public qb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ec2) obj).r2();
                return;
            case 1:
                Iterator it = ((w95) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                h3a h3aVar = (h3a) obj;
                if (!qj5.b && h3aVar.getParent() != null) {
                    ((View) h3aVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import java.util.Iterator;
public final class mf2 implements zn {
    public final byte a;
    public final Object b;

    public mf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dg2) obj).y2();
                return;
            case 1:
                Iterator it = ((jl5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                return;
            default:
                gia giaVar = (gia) obj;
                if (!yu5.b && giaVar.getParent() != null) {
                    ((View) giaVar.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

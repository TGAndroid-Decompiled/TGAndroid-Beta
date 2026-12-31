package defpackage;

import android.util.Property;
import android.view.View;
public final class qx1 extends Property {
    public final byte a;

    public qx1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((hc2) obj).ze);
            case 2:
                return Float.valueOf(((qi8) obj).a);
            case 3:
                return Float.valueOf(((c99) obj).w);
            default:
                return Float.valueOf(((qxe) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((hc2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((qi8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((c99) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                qxe qxeVar = (qxe) obj;
                qxeVar.h = ((Float) obj2).floatValue();
                qxeVar.invalidate();
                return;
        }
    }
}

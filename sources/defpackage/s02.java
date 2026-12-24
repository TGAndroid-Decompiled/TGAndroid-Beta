package defpackage;

import android.util.Property;
import android.view.View;
public final class s02 extends Property {
    public final byte a;

    public s02(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((eg2) obj).le);
            case 2:
                return Float.valueOf(((iu8) obj).a);
            case 3:
                return Float.valueOf(((bm9) obj).w);
            default:
                return Float.valueOf(((nbc) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((eg2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((iu8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((bm9) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                nbc nbcVar = (nbc) obj;
                nbcVar.h = ((Float) obj2).floatValue();
                nbcVar.invalidate();
                return;
        }
    }
}

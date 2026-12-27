package defpackage;

import android.util.Property;
import android.view.View;
public final class l02 extends Property {
    public final byte a;

    public l02(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((wf2) obj).le);
            case 2:
                return Float.valueOf(((eu8) obj).a);
            case 3:
                return Float.valueOf(((vl9) obj).w);
            default:
                return Float.valueOf(((pud) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((wf2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((eu8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((vl9) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                pud pudVar = (pud) obj;
                pudVar.h = ((Float) obj2).floatValue();
                pudVar.invalidate();
                return;
        }
    }
}

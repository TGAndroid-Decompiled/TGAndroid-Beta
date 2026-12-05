package defpackage;

import android.util.Property;
import android.view.View;
public final class ry1 extends Property {
    public final byte a;

    public ry1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((ld2) obj).Ad);
            case 2:
                return Float.valueOf(((uj8) obj).a);
            case 3:
                return Float.valueOf(((za9) obj).w);
            default:
                return Float.valueOf(((gyb) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((ld2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((uj8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((za9) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                gyb gybVar = (gyb) obj;
                gybVar.h = ((Float) obj2).floatValue();
                gybVar.invalidate();
                return;
        }
    }
}

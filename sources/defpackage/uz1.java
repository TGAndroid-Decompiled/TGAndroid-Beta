package defpackage;

import android.util.Property;
import android.view.View;
public final class uz1 extends Property {
    public final byte a;

    public uz1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((bf2) obj).be);
            case 2:
                return Float.valueOf(((vs8) obj).a);
            case 3:
                return Float.valueOf(((hk9) obj).w);
            default:
                return Float.valueOf(((l9c) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((bf2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((vs8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((hk9) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                l9c l9cVar = (l9c) obj;
                l9cVar.h = ((Float) obj2).floatValue();
                l9cVar.invalidate();
                return;
        }
    }
}

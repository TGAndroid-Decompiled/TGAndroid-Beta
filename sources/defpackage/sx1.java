package defpackage;

import android.util.Property;
import android.view.View;
public final class sx1 extends Property {
    public final byte a;

    public sx1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((fc2) obj).xd);
            case 2:
                return Float.valueOf(((sg8) obj).a);
            case 3:
                return Float.valueOf(((w79) obj).w);
            default:
                return Float.valueOf(((rub) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((fc2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((sg8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((w79) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                rub rubVar = (rub) obj;
                rubVar.h = ((Float) obj2).floatValue();
                rubVar.invalidate();
                return;
        }
    }
}

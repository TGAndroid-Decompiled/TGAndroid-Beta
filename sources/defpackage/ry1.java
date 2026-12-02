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
                return Float.valueOf(((ni8) obj).a);
            case 3:
                return Float.valueOf(((r99) obj).w);
            default:
                return Float.valueOf(((rwb) obj).h);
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
                ((ni8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((r99) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                rwb rwbVar = (rwb) obj;
                rwbVar.h = ((Float) obj2).floatValue();
                rwbVar.invalidate();
                return;
        }
    }
}

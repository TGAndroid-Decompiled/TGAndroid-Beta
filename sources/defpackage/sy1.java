package defpackage;

import android.util.Property;
import android.view.View;
public final class sy1 extends Property {
    public final byte a;

    public sy1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((md2) obj).Ad);
            case 2:
                return Float.valueOf(((ni8) obj).a);
            case 3:
                return Float.valueOf(((s99) obj).w);
            default:
                return Float.valueOf(((qwb) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((md2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((ni8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((s99) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                qwb qwbVar = (qwb) obj;
                qwbVar.h = ((Float) obj2).floatValue();
                qwbVar.invalidate();
                return;
        }
    }
}

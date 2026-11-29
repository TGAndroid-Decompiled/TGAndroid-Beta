package defpackage;

import android.util.Property;
import android.view.View;
public final class qy1 extends Property {
    public final byte a;

    public qy1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((bd2) obj).xd);
            case 2:
                return Float.valueOf(((uf8) obj).a);
            case 3:
                return Float.valueOf(((x69) obj).w);
            default:
                return Float.valueOf(((wtb) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((bd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((uf8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((x69) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                wtb wtbVar = (wtb) obj;
                wtbVar.h = ((Float) obj2).floatValue();
                wtbVar.invalidate();
                return;
        }
    }
}

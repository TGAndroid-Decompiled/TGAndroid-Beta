package defpackage;

import android.util.Property;
import android.view.View;
public final class bz1 extends Property {
    public final byte a;

    public bz1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((vd2) obj).yd);
            case 2:
                return Float.valueOf(((jl8) obj).a);
            case 3:
                return Float.valueOf(((nc9) obj).w);
            default:
                return Float.valueOf(((hzb) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((vd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((jl8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((nc9) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                hzb hzbVar = (hzb) obj;
                hzbVar.h = ((Float) obj2).floatValue();
                hzbVar.invalidate();
                return;
        }
    }
}

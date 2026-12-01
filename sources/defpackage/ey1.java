package defpackage;

import android.util.Property;
import android.view.View;
public final class ey1 extends Property {
    public final byte a;

    public ey1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((yc2) obj).xd);
            case 2:
                return Float.valueOf(((wh8) obj).a);
            case 3:
                return Float.valueOf(((y89) obj).w);
            default:
                return Float.valueOf(((wvb) obj).h);
        }
    }

    @Override
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                return;
            case 1:
                ((yc2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                return;
            case 2:
                ((wh8) obj).b(((Float) obj2).floatValue());
                return;
            case 3:
                ((y89) obj).setTransitionProgress(((Float) obj2).floatValue());
                return;
            default:
                wvb wvbVar = (wvb) obj;
                wvbVar.h = ((Float) obj2).floatValue();
                wvbVar.invalidate();
                return;
        }
    }
}

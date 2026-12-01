package defpackage;

import android.graphics.Path;
import android.view.View;
public final class dx5 implements shc {
    public final byte a;
    public final float b;
    public final float c;
    public final View d;

    public dx5(View view, float f, float f2, byte b) {
        this.a = b;
        this.d = view;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                ((ex5) view).a(f2, f, (Path) obj);
                return;
            default:
                Boolean bool = (Boolean) obj;
                ((ioa) view).n(f2, f);
                return;
        }
    }
}

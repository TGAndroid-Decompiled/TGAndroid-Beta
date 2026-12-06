package defpackage;

import android.graphics.Path;
import android.view.View;
public final class ny5 implements mkc {
    public final byte a;
    public final float b;
    public final float c;
    public final View d;

    public ny5(View view, float f, float f2, byte b) {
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
                ((oy5) view).b(f2, f, (Path) obj);
                return;
            default:
                Boolean bool = (Boolean) obj;
                ((sqa) view).n(f2, f);
                return;
        }
    }
}

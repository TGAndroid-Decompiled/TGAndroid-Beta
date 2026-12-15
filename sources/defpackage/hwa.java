package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class hwa extends FrameLayout {
    public final gwa a;
    public float b;
    public float c;
    public boolean d;
    public final jwa e;

    public hwa(jwa jwaVar, Context context) {
        super(context);
        this.e = jwaVar;
        setVisibility(4);
        gwa gwaVar = new gwa(jwaVar, context, (byte) 1);
        this.a = gwaVar;
        addView(gwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        jwa jwaVar = this.e;
        gwa gwaVar = jwaVar.M;
        if (gwaVar == null) {
            return;
        }
        setTranslationX((gwaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((jwaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        gwa gwaVar;
        int i2 = 4;
        if (this.d && (gwaVar = this.e.M) != null) {
            i = gwaVar.getVisibility();
        } else {
            i = 4;
        }
        if (i == 0) {
            i2 = 0;
        }
        setVisibility(i2);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class kwa extends FrameLayout {
    public final jwa a;
    public float b;
    public float c;
    public boolean d;
    public final mwa e;

    public kwa(mwa mwaVar, Context context) {
        super(context);
        this.e = mwaVar;
        setVisibility(4);
        jwa jwaVar = new jwa(mwaVar, context, (byte) 1);
        this.a = jwaVar;
        addView(jwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        mwa mwaVar = this.e;
        jwa jwaVar = mwaVar.M;
        if (jwaVar == null) {
            return;
        }
        setTranslationX((jwaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((mwaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        jwa jwaVar;
        int i2 = 4;
        if (this.d && (jwaVar = this.e.M) != null) {
            i = jwaVar.getVisibility();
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

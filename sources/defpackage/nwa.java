package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class nwa extends FrameLayout {
    public final mwa a;
    public float b;
    public float c;
    public boolean d;
    public final pwa e;

    public nwa(pwa pwaVar, Context context) {
        super(context);
        this.e = pwaVar;
        setVisibility(4);
        mwa mwaVar = new mwa(pwaVar, context, (byte) 1);
        this.a = mwaVar;
        addView(mwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        pwa pwaVar = this.e;
        mwa mwaVar = pwaVar.M;
        if (mwaVar == null) {
            return;
        }
        setTranslationX((mwaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((pwaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        mwa mwaVar;
        int i2 = 4;
        if (this.d && (mwaVar = this.e.M) != null) {
            i = mwaVar.getVisibility();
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

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class lwa extends FrameLayout {
    public final kwa a;
    public float b;
    public float c;
    public boolean d;
    public final nwa e;

    public lwa(nwa nwaVar, Context context) {
        super(context);
        this.e = nwaVar;
        setVisibility(4);
        kwa kwaVar = new kwa(nwaVar, context, (byte) 1);
        this.a = kwaVar;
        addView(kwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        nwa nwaVar = this.e;
        kwa kwaVar = nwaVar.M;
        if (kwaVar == null) {
            return;
        }
        setTranslationX((kwaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((nwaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        kwa kwaVar;
        int i2 = 4;
        if (this.d && (kwaVar = this.e.M) != null) {
            i = kwaVar.getVisibility();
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

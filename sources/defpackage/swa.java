package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class swa extends FrameLayout {
    public final rwa a;
    public float b;
    public float c;
    public boolean d;
    public final uwa e;

    public swa(uwa uwaVar, Context context) {
        super(context);
        this.e = uwaVar;
        setVisibility(4);
        rwa rwaVar = new rwa(uwaVar, context, (byte) 1);
        this.a = rwaVar;
        addView(rwaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        uwa uwaVar = this.e;
        rwa rwaVar = uwaVar.P;
        if (rwaVar == null) {
            return;
        }
        setTranslationX((rwaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((uwaVar.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        rwa rwaVar;
        int i2 = 4;
        if (this.d && (rwaVar = this.e.P) != null) {
            i = rwaVar.getVisibility();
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

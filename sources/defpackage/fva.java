package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class fva extends FrameLayout {
    public final eva a;
    public float b;
    public float c;
    public boolean d;
    public final hva e;

    public fva(hva hvaVar, Context context) {
        super(context);
        this.e = hvaVar;
        setVisibility(4);
        eva evaVar = new eva(hvaVar, context, (byte) 1);
        this.a = evaVar;
        addView(evaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        hva hvaVar = this.e;
        eva evaVar = hvaVar.M;
        if (evaVar == null) {
            return;
        }
        setTranslationX((evaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((hvaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        eva evaVar;
        int i2 = 4;
        if (this.d && (evaVar = this.e.M) != null) {
            i = evaVar.getVisibility();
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

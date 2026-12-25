package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class h5b extends FrameLayout {
    public final g5b a;
    public float b;
    public float c;
    public boolean d;
    public final j5b e;

    public h5b(j5b j5bVar, Context context) {
        super(context);
        this.e = j5bVar;
        setVisibility(4);
        g5b g5bVar = new g5b(j5bVar, context, (byte) 1);
        this.a = g5bVar;
        addView(g5bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        j5b j5bVar = this.e;
        g5b g5bVar = j5bVar.P;
        if (g5bVar == null) {
            return;
        }
        setTranslationX((g5bVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((j5bVar.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        g5b g5bVar;
        int i2 = 4;
        if (this.d && (g5bVar = this.e.P) != null) {
            i = g5bVar.getVisibility();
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

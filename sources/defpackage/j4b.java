package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class j4b extends FrameLayout {
    public final i4b a;
    public float b;
    public float c;
    public boolean d;
    public final l4b e;

    public j4b(l4b l4bVar, Context context) {
        super(context);
        this.e = l4bVar;
        setVisibility(4);
        i4b i4bVar = new i4b(l4bVar, context, (byte) 1);
        this.a = i4bVar;
        addView(i4bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        l4b l4bVar = this.e;
        i4b i4bVar = l4bVar.P;
        if (i4bVar == null) {
            return;
        }
        setTranslationX((i4bVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((l4bVar.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        i4b i4bVar;
        int i2 = 4;
        if (this.d && (i4bVar = this.e.P) != null) {
            i = i4bVar.getVisibility();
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

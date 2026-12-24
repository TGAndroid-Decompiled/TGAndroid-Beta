package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class g6b extends FrameLayout {
    public final f6b a;
    public float b;
    public float c;
    public boolean d;
    public final i6b e;

    public g6b(i6b i6bVar, Context context) {
        super(context);
        this.e = i6bVar;
        setVisibility(4);
        f6b f6bVar = new f6b(i6bVar, context, (byte) 1);
        this.a = f6bVar;
        addView(f6bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        i6b i6bVar = this.e;
        f6b f6bVar = i6bVar.P;
        if (f6bVar == null) {
            return;
        }
        setTranslationX((f6bVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((i6bVar.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        f6b f6bVar;
        int i2 = 4;
        if (this.d && (f6bVar = this.e.P) != null) {
            i = f6bVar.getVisibility();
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

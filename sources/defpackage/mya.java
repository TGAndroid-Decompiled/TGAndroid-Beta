package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class mya extends FrameLayout {
    public final lya a;
    public float b;
    public float c;
    public boolean d;
    public final oya e;

    public mya(oya oyaVar, Context context) {
        super(context);
        this.e = oyaVar;
        setVisibility(4);
        lya lyaVar = new lya(oyaVar, context, (byte) 1);
        this.a = lyaVar;
        addView(lyaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        oya oyaVar = this.e;
        lya lyaVar = oyaVar.M;
        if (lyaVar == null) {
            return;
        }
        setTranslationX((lyaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((oyaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        lya lyaVar;
        int i2 = 4;
        if (this.d && (lyaVar = this.e.M) != null) {
            i = lyaVar.getVisibility();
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

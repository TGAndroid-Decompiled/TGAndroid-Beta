package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ksa extends FrameLayout {
    public final isa a;
    public float b;
    public float c;
    public boolean d;
    public final osa e;

    public ksa(osa osaVar, Context context) {
        super(context);
        this.e = osaVar;
        setVisibility(4);
        isa isaVar = new isa(osaVar, context, (byte) 1);
        this.a = isaVar;
        addView(isaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        osa osaVar = this.e;
        isa isaVar = osaVar.M;
        if (isaVar == null) {
            return;
        }
        setTranslationX((isaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((osaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        isa isaVar;
        int i2 = 4;
        if (this.d && (isaVar = this.e.M) != null) {
            i = isaVar.getVisibility();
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

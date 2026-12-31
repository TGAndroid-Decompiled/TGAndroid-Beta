package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class aqa extends FrameLayout {
    public final zpa a;
    public float b;
    public float c;
    public boolean d;
    public final cqa e;

    public aqa(cqa cqaVar, Context context) {
        super(context);
        this.e = cqaVar;
        setVisibility(4);
        zpa zpaVar = new zpa(cqaVar, context, (byte) 1);
        this.a = zpaVar;
        addView(zpaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        cqa cqaVar = this.e;
        zpa zpaVar = cqaVar.P;
        if (zpaVar == null) {
            return;
        }
        setTranslationX((zpaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((cqaVar.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        zpa zpaVar;
        int i2 = 4;
        if (this.d && (zpaVar = this.e.P) != null) {
            i = zpaVar.getVisibility();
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

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class iua extends FrameLayout {
    public final hua a;
    public float b;
    public float c;
    public boolean d;
    public final kua e;

    public iua(kua kuaVar, Context context) {
        super(context);
        this.e = kuaVar;
        setVisibility(4);
        hua huaVar = new hua(kuaVar, context, (byte) 1);
        this.a = huaVar;
        addView(huaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        kua kuaVar = this.e;
        hua huaVar = kuaVar.M;
        if (huaVar == null) {
            return;
        }
        setTranslationX((huaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((kuaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        hua huaVar;
        int i2 = 4;
        if (this.d && (huaVar = this.e.M) != null) {
            i = huaVar.getVisibility();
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

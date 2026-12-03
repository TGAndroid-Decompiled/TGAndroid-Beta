package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class lsa extends FrameLayout {
    public final jsa a;
    public float b;
    public float c;
    public boolean d;
    public final psa e;

    public lsa(psa psaVar, Context context) {
        super(context);
        this.e = psaVar;
        setVisibility(4);
        jsa jsaVar = new jsa(psaVar, context, (byte) 1);
        this.a = jsaVar;
        addView(jsaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        psa psaVar = this.e;
        jsa jsaVar = psaVar.M;
        if (jsaVar == null) {
            return;
        }
        setTranslationX((jsaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((psaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        jsa jsaVar;
        int i2 = 4;
        if (this.d && (jsaVar = this.e.M) != null) {
            i = jsaVar.getVisibility();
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

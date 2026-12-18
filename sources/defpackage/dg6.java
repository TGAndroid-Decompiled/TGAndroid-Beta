package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class dg6 extends FrameLayout {
    public final ImageView a;
    public final t3b b;
    public final iq0 c;
    public final t3b d;
    public cg6 e;
    public bg6 f;

    public dg6(ig6 ig6Var, Context context, f6c f6cVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = ig6.Q2;
        int i3 = ig6Var.v0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m7c.s(imageView, j6c.uk, f6cVar, PorterDuff.Mode.SRC_IN);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, zdf.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        t3bVar.setWidthWrapContent(true);
        m7c.W(t3bVar, j6c.d5, f6cVar);
        t3bVar.setTextSize(14);
        boolean z = on6.a0;
        int i4 = (z ? 5 : 3) | 16;
        if (z) {
            f = 30.0f;
        } else {
            f = 60.0f;
        }
        if (z) {
            f2 = 60.0f;
        } else {
            f2 = 30.0f;
        }
        addView(t3bVar, zdf.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.d = t3bVar2;
        t3bVar2.setTextColor(-1);
        t3bVar2.setWidthWrapContent(true);
        t3bVar2.setTypeface(cm.o());
        t3bVar2.setTextSize(14);
        iq0 iq0Var = new iq0(this, context, f6cVar);
        this.c = iq0Var;
        iq0Var.setWillNotDraw(false);
        iq0Var.addView(t3bVar2, zdf.e(-2, -2, 17));
        addView(iq0Var, zdf.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(f), 1073741824));
    }
}

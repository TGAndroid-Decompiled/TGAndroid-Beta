package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class u76 extends FrameLayout {
    public final ImageView a;
    public final kpa b;
    public final xp0 c;
    public final kpa d;
    public t76 e;
    public s76 f;

    public u76(z76 z76Var, Context context, wue wueVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = z76.Q2;
        int i3 = z76Var.v0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        bwe.s(imageView, ave.uk, wueVar, PorterDuff.Mode.SRC_IN);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, g2i.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        kpaVar.setWidthWrapContent(true);
        bwe.W(kpaVar, ave.d5, wueVar);
        kpaVar.setTextSize(14);
        boolean z = rf6.a0;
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
        addView(kpaVar, g2i.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.d = kpaVar2;
        kpaVar2.setTextColor(-1);
        kpaVar2.setWidthWrapContent(true);
        kpaVar2.setTypeface(pm.o());
        kpaVar2.setTextSize(14);
        xp0 xp0Var = new xp0(this, context, wueVar);
        this.c = xp0Var;
        xp0Var.setWillNotDraw(false);
        xp0Var.addView(kpaVar2, g2i.e(-2, -2, 17));
        addView(xp0Var, g2i.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
    }
}

package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ua6 extends FrameLayout {
    public final ImageView a;
    public final sva b;
    public final sp0 c;
    public final sva d;
    public ta6 e;
    public sa6 f;

    public ua6(za6 za6Var, Context context, rxb rxbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = za6.N2;
        int i3 = za6Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        xyb.s(imageView, vxb.uk, rxbVar, PorterDuff.Mode.SRC_IN);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, x2f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        sva svaVar = new sva(context);
        this.b = svaVar;
        svaVar.setWidthWrapContent(true);
        xyb.W(svaVar, vxb.d5, rxbVar);
        svaVar.setTextSize(14);
        boolean z = fi6.a0;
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
        addView(svaVar, x2f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        sva svaVar2 = new sva(context);
        this.d = svaVar2;
        svaVar2.setTextColor(-1);
        svaVar2.setWidthWrapContent(true);
        svaVar2.setTypeface(bm.o());
        svaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, rxbVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(svaVar2, x2f.e(-2, -2, 17));
        addView(sp0Var, x2f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}

package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class lb6 extends FrameLayout {
    public final ImageView a;
    public final xxa b;
    public final qp0 c;
    public final xxa d;
    public kb6 e;
    public jb6 f;

    public lb6(qb6 qb6Var, Context context, k0c k0cVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = qb6.N2;
        int i3 = qb6Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r1c.s(imageView, p0c.uk, k0cVar, PorterDuff.Mode.SRC_IN);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, o6f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        xxaVar.setWidthWrapContent(true);
        r1c.W(xxaVar, p0c.d5, k0cVar);
        xxaVar.setTextSize(14);
        boolean z = wi6.a0;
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
        addView(xxaVar, o6f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        xxa xxaVar2 = new xxa(context);
        this.d = xxaVar2;
        xxaVar2.setTextColor(-1);
        xxaVar2.setWidthWrapContent(true);
        xxaVar2.setTypeface(bm.o());
        xxaVar2.setTextSize(14);
        qp0 qp0Var = new qp0(this, context, k0cVar);
        this.c = qp0Var;
        qp0Var.setWillNotDraw(false);
        qp0Var.addView(xxaVar2, o6f.e(-2, -2, 17));
        addView(qp0Var, o6f.c(-1.0f, -1));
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

package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class n66 extends FrameLayout {
    public final ImageView a;
    public final xpa b;
    public final jo0 c;
    public final xpa d;
    public m66 e;
    public l66 f;

    public n66(s66 s66Var, Context context, trb trbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = s66.R2;
        int i3 = s66Var.u0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        vsb.s(imageView, xrb.Ck, trbVar, PorterDuff.Mode.SRC_IN);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, rwe.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        xpaVar.setWidthWrapContent(true);
        vsb.W(xpaVar, xrb.j5, trbVar);
        xpaVar.setTextSize(14);
        boolean z = xd6.a0;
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
        addView(xpaVar, rwe.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.d = xpaVar2;
        xpaVar2.setTextColor(-1);
        xpaVar2.setWidthWrapContent(true);
        xpaVar2.setTypeface(hl.o());
        xpaVar2.setTextSize(14);
        jo0 jo0Var = new jo0(this, context, trbVar);
        this.c = jo0Var;
        jo0Var.setWillNotDraw(false);
        jo0Var.addView(xpaVar2, rwe.e(-2, -2, 17));
        addView(jo0Var, rwe.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
    }
}

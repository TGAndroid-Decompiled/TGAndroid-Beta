package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class mh6 extends FrameLayout {
    public final ImageView a;
    public final p5b b;
    public final ir0 c;
    public final p5b d;
    public lh6 e;
    public kh6 f;

    public mh6(rh6 rh6Var, Context context, h8c h8cVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = rh6.Q2;
        int i3 = rh6Var.v0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        n9c.s(imageView, l8c.uk, h8cVar, PorterDuff.Mode.SRC_IN);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, mgf.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        p5bVar.setWidthWrapContent(true);
        n9c.W(p5bVar, l8c.d5, h8cVar);
        p5bVar.setTextSize(14);
        boolean z = xo6.a0;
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
        addView(p5bVar, mgf.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        p5b p5bVar2 = new p5b(context);
        this.d = p5bVar2;
        p5bVar2.setTextColor(-1);
        p5bVar2.setWidthWrapContent(true);
        p5bVar2.setTypeface(cn.o());
        p5bVar2.setTextSize(14);
        ir0 ir0Var = new ir0(this, context, h8cVar);
        this.c = ir0Var;
        ir0Var.setWillNotDraw(false);
        ir0Var.addView(p5bVar2, mgf.e(-2, -2, 17));
        addView(ir0Var, mgf.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
    }
}

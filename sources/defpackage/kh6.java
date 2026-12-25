package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class kh6 extends FrameLayout {
    public final ImageView a;
    public final q4b b;
    public final hr0 c;
    public final q4b d;
    public jh6 e;
    public ih6 f;

    public kh6(ph6 ph6Var, Context context, z6c z6cVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = ph6.Q2;
        int i3 = ph6Var.v0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        f8c.s(imageView, d7c.uk, z6cVar, PorterDuff.Mode.SRC_IN);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, eff.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        q4bVar.setWidthWrapContent(true);
        f8c.W(q4bVar, d7c.d5, z6cVar);
        q4bVar.setTextSize(14);
        boolean z = uo6.a0;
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
        addView(q4bVar, eff.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.d = q4bVar2;
        q4bVar2.setTextColor(-1);
        q4bVar2.setWidthWrapContent(true);
        q4bVar2.setTypeface(cn.o());
        q4bVar2.setTextSize(14);
        hr0 hr0Var = new hr0(this, context, z6cVar);
        this.c = hr0Var;
        hr0Var.setWillNotDraw(false);
        hr0Var.addView(q4bVar2, eff.e(-2, -2, 17));
        addView(hr0Var, eff.c(-1.0f, -1));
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

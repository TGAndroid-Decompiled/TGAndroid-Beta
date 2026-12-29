package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fb6 extends FrameLayout {
    public final ImageView a;
    public final bwa b;
    public final fq0 c;
    public final bwa d;
    public eb6 e;
    public db6 f;

    public fb6(kb6 kb6Var, Context context, ule uleVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = kb6.Q2;
        int i3 = kb6Var.v0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ane.s(imageView, yle.uk, uleVar, PorterDuff.Mode.SRC_IN);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, euh.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        bwaVar.setWidthWrapContent(true);
        ane.W(bwaVar, yle.d5, uleVar);
        bwaVar.setTextSize(14);
        boolean z = fj6.a0;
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
        addView(bwaVar, euh.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.d = bwaVar2;
        bwaVar2.setTextColor(-1);
        bwaVar2.setWidthWrapContent(true);
        bwaVar2.setTypeface(nm.o());
        bwaVar2.setTextSize(14);
        fq0 fq0Var = new fq0(this, context, uleVar);
        this.c = fq0Var;
        fq0Var.setWillNotDraw(false);
        fq0Var.addView(bwaVar2, euh.e(-2, -2, 17));
        addView(fq0Var, euh.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(f), 1073741824));
    }
}

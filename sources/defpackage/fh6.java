package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fh6 extends FrameLayout {
    public final ImageView a;
    public final i5b b;
    public final dr0 c;
    public final i5b d;
    public eh6 e;
    public dh6 f;

    public fh6(kh6 kh6Var, Context context, krd krdVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = kh6.Q2;
        int i3 = kh6Var.v0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        qsd.s(imageView, ord.uk, krdVar, PorterDuff.Mode.SRC_IN);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, tzg.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        i5bVar.setWidthWrapContent(true);
        qsd.W(i5bVar, ord.d5, krdVar);
        i5bVar.setTextSize(14);
        boolean z = qo6.a0;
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
        addView(i5bVar, tzg.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        i5b i5bVar2 = new i5b(context);
        this.d = i5bVar2;
        i5bVar2.setTextColor(-1);
        i5bVar2.setWidthWrapContent(true);
        i5bVar2.setTypeface(an.o());
        i5bVar2.setTextSize(14);
        dr0 dr0Var = new dr0(this, context, krdVar);
        this.c = dr0Var;
        dr0Var.setWillNotDraw(false);
        dr0Var.addView(i5bVar2, tzg.e(-2, -2, 17));
        addView(dr0Var, tzg.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
    }
}

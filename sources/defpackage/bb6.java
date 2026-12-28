package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class bb6 extends FrameLayout {
    public final ImageView a;
    public final hua b;
    public final fq0 c;
    public final hua d;
    public ab6 e;
    public za6 f;

    public bb6(gb6 gb6Var, Context context, wie wieVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = gb6.Q2;
        int i3 = gb6Var.v0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        cke.s(imageView, aje.uk, wieVar, PorterDuff.Mode.SRC_IN);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, nqh.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        hua huaVar = new hua(context);
        this.b = huaVar;
        huaVar.setWidthWrapContent(true);
        cke.W(huaVar, aje.d5, wieVar);
        huaVar.setTextSize(14);
        boolean z = ki6.a0;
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
        addView(huaVar, nqh.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        hua huaVar2 = new hua(context);
        this.d = huaVar2;
        huaVar2.setTextColor(-1);
        huaVar2.setWidthWrapContent(true);
        huaVar2.setTypeface(nm.o());
        huaVar2.setTextSize(14);
        fq0 fq0Var = new fq0(this, context, wieVar);
        this.c = fq0Var;
        fq0Var.setWillNotDraw(false);
        fq0Var.addView(huaVar2, nqh.e(-2, -2, 17));
        addView(fq0Var, nqh.c(-1.0f, -1));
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

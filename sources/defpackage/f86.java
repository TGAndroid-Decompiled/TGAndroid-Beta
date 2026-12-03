package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class f86 extends FrameLayout {
    public final ImageView a;
    public final ura b;
    public final hp0 c;
    public final ura d;
    public e86 e;
    public d86 f;

    public f86(k86 k86Var, Context context, stb stbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = k86.N2;
        int i3 = k86Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        uub.s(imageView, wtb.Ck, stbVar, PorterDuff.Mode.SRC_IN);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, sye.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        ura uraVar = new ura(context);
        this.b = uraVar;
        uraVar.setWidthWrapContent(true);
        uub.W(uraVar, wtb.j5, stbVar);
        uraVar.setTextSize(14);
        boolean z = qf6.a0;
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
        addView(uraVar, sye.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        ura uraVar2 = new ura(context);
        this.d = uraVar2;
        uraVar2.setTextColor(-1);
        uraVar2.setWidthWrapContent(true);
        uraVar2.setTypeface(pl.o());
        uraVar2.setTextSize(14);
        hp0 hp0Var = new hp0(this, context, stbVar);
        this.c = hp0Var;
        hp0Var.setWillNotDraw(false);
        hp0Var.addView(uraVar2, sye.e(-2, -2, 17));
        addView(hp0Var, sye.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(f), 1073741824));
    }
}

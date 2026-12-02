package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class e86 extends FrameLayout {
    public final ImageView a;
    public final ura b;
    public final gp0 c;
    public final ura d;
    public d86 e;
    public c86 f;

    public e86(j86 j86Var, Context context, stb stbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = j86.N2;
        int i3 = j86Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        vub.s(imageView, xtb.Ck, stbVar, PorterDuff.Mode.SRC_IN);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, tye.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        ura uraVar = new ura(context);
        this.b = uraVar;
        uraVar.setWidthWrapContent(true);
        vub.W(uraVar, xtb.j5, stbVar);
        uraVar.setTextSize(14);
        boolean z = pf6.a0;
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
        addView(uraVar, tye.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        ura uraVar2 = new ura(context);
        this.d = uraVar2;
        uraVar2.setTextColor(-1);
        uraVar2.setWidthWrapContent(true);
        uraVar2.setTypeface(ol.o());
        uraVar2.setTextSize(14);
        gp0 gp0Var = new gp0(this, context, stbVar);
        this.c = gp0Var;
        gp0Var.setWillNotDraw(false);
        gp0Var.addView(uraVar2, tye.e(-2, -2, 17));
        addView(gp0Var, tye.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(f), 1073741824));
    }
}

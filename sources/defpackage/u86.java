package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class u86 extends FrameLayout {
    public final ImageView a;
    public final tta b;
    public final mp0 c;
    public final tta d;
    public t86 e;
    public s86 f;

    public u86(z86 z86Var, Context context, nvb nvbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = z86.N2;
        int i3 = z86Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        qwb.s(imageView, svb.Ak, nvbVar, PorterDuff.Mode.SRC_IN);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, n0f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        ttaVar.setWidthWrapContent(true);
        qwb.W(ttaVar, svb.j5, nvbVar);
        ttaVar.setTextSize(14);
        boolean z = fg6.a0;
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
        addView(ttaVar, n0f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        tta ttaVar2 = new tta(context);
        this.d = ttaVar2;
        ttaVar2.setTextColor(-1);
        ttaVar2.setWidthWrapContent(true);
        ttaVar2.setTypeface(ul.o());
        ttaVar2.setTextSize(14);
        mp0 mp0Var = new mp0(this, context, nvbVar);
        this.c = mp0Var;
        mp0Var.setWillNotDraw(false);
        mp0Var.addView(ttaVar2, n0f.e(-2, -2, 17));
        addView(mp0Var, n0f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(f), 1073741824));
    }
}

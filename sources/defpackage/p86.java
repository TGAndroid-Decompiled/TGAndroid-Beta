package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class p86 extends FrameLayout {
    public final ImageView a;
    public final gta b;
    public final hp0 c;
    public final gta d;
    public o86 e;
    public n86 f;

    public p86(u86 u86Var, Context context, hvb hvbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = u86.N2;
        int i3 = u86Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jwb.s(imageView, lvb.Ck, hvbVar, PorterDuff.Mode.SRC_IN);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, j0f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        gtaVar.setWidthWrapContent(true);
        jwb.W(gtaVar, lvb.j5, hvbVar);
        gtaVar.setTextSize(14);
        boolean z = ag6.a0;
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
        addView(gtaVar, j0f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        gta gtaVar2 = new gta(context);
        this.d = gtaVar2;
        gtaVar2.setTextColor(-1);
        gtaVar2.setWidthWrapContent(true);
        gtaVar2.setTypeface(pl.o());
        gtaVar2.setTextSize(14);
        hp0 hp0Var = new hp0(this, context, hvbVar);
        this.c = hp0Var;
        hp0Var.setWillNotDraw(false);
        hp0Var.addView(gtaVar2, j0f.e(-2, -2, 17));
        addView(hp0Var, j0f.c(-1.0f, -1));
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

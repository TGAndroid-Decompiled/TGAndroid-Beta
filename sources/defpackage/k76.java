package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class k76 extends FrameLayout {
    public final ImageView a;
    public final dra b;
    public final uo0 c;
    public final dra d;
    public j76 e;
    public i76 f;

    public k76(p76 p76Var, Context context, ysb ysbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = p76.N2;
        int i3 = p76Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        aub.s(imageView, ctb.Ck, ysbVar, PorterDuff.Mode.SRC_IN);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, uxe.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        dra draVar = new dra(context);
        this.b = draVar;
        draVar.setWidthWrapContent(true);
        aub.W(draVar, ctb.j5, ysbVar);
        draVar.setTextSize(14);
        boolean z = ve6.a0;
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
        addView(draVar, uxe.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        dra draVar2 = new dra(context);
        this.d = draVar2;
        draVar2.setTextColor(-1);
        draVar2.setWidthWrapContent(true);
        draVar2.setTypeface(gl.o());
        draVar2.setTextSize(14);
        uo0 uo0Var = new uo0(this, context, ysbVar);
        this.c = uo0Var;
        uo0Var.setWillNotDraw(false);
        uo0Var.addView(draVar2, uxe.e(-2, -2, 17));
        addView(uo0Var, uxe.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
    }
}

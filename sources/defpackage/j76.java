package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class j76 extends FrameLayout {
    public final ImageView a;
    public final ara b;
    public final uo0 c;
    public final ara d;
    public i76 e;
    public h76 f;

    public j76(o76 o76Var, Context context, vsb vsbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = o76.N2;
        int i3 = o76Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        xtb.s(imageView, zsb.Ck, vsbVar, PorterDuff.Mode.SRC_IN);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, rxe.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        ara araVar = new ara(context);
        this.b = araVar;
        araVar.setWidthWrapContent(true);
        xtb.W(araVar, zsb.j5, vsbVar);
        araVar.setTextSize(14);
        boolean z = ue6.a0;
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
        addView(araVar, rxe.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        ara araVar2 = new ara(context);
        this.d = araVar2;
        araVar2.setTextColor(-1);
        araVar2.setWidthWrapContent(true);
        araVar2.setTypeface(gl.o());
        araVar2.setTextSize(14);
        uo0 uo0Var = new uo0(this, context, vsbVar);
        this.c = uo0Var;
        uo0Var.setWillNotDraw(false);
        uo0Var.addView(araVar2, rxe.e(-2, -2, 17));
        addView(uo0Var, rxe.c(-1.0f, -1));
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

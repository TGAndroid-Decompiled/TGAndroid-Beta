package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class j76 extends FrameLayout {
    public final ImageView a;
    public final era b;
    public final uo0 c;
    public final era d;
    public i76 e;
    public h76 f;

    public j76(o76 o76Var, Context context, atb atbVar) {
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
        cub.s(imageView, etb.Ck, atbVar, PorterDuff.Mode.SRC_IN);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, vxe.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        era eraVar = new era(context);
        this.b = eraVar;
        eraVar.setWidthWrapContent(true);
        cub.W(eraVar, etb.j5, atbVar);
        eraVar.setTextSize(14);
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
        addView(eraVar, vxe.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        era eraVar2 = new era(context);
        this.d = eraVar2;
        eraVar2.setTextColor(-1);
        eraVar2.setWidthWrapContent(true);
        eraVar2.setTypeface(gl.o());
        eraVar2.setTextSize(14);
        uo0 uo0Var = new uo0(this, context, atbVar);
        this.c = uo0Var;
        uo0Var.setWillNotDraw(false);
        uo0Var.addView(eraVar2, vxe.e(-2, -2, 17));
        addView(uo0Var, vxe.c(-1.0f, -1));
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

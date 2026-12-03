package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class d86 extends FrameLayout {
    public final ImageView a;
    public final tra b;
    public final gp0 c;
    public final tra d;
    public c86 e;
    public b86 f;

    public d86(i86 i86Var, Context context, rtb rtbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = i86.N2;
        int i3 = i86Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        uub.s(imageView, wtb.Ck, rtbVar, PorterDuff.Mode.SRC_IN);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, sye.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        tra traVar = new tra(context);
        this.b = traVar;
        traVar.setWidthWrapContent(true);
        uub.W(traVar, wtb.j5, rtbVar);
        traVar.setTextSize(14);
        boolean z = of6.a0;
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
        addView(traVar, sye.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        tra traVar2 = new tra(context);
        this.d = traVar2;
        traVar2.setTextColor(-1);
        traVar2.setWidthWrapContent(true);
        traVar2.setTypeface(ol.o());
        traVar2.setTextSize(14);
        gp0 gp0Var = new gp0(this, context, rtbVar);
        this.c = gp0Var;
        gp0Var.setWillNotDraw(false);
        gp0Var.addView(traVar2, sye.e(-2, -2, 17));
        addView(gp0Var, sye.c(-1.0f, -1));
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

package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class aa6 extends FrameLayout {
    public final ImageView a;
    public final qua b;
    public final rp0 c;
    public final qua d;
    public z96 e;
    public y96 f;

    public aa6(fa6 fa6Var, Context context, iwb iwbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = fa6.N2;
        int i3 = fa6Var.s0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lxb.s(imageView, nwb.Ak, iwbVar, PorterDuff.Mode.SRC_IN);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, k1f.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        qua quaVar = new qua(context);
        this.b = quaVar;
        quaVar.setWidthWrapContent(true);
        lxb.W(quaVar, nwb.j5, iwbVar);
        quaVar.setTextSize(14);
        boolean z = kh6.a0;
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
        addView(quaVar, k1f.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        qua quaVar2 = new qua(context);
        this.d = quaVar2;
        quaVar2.setTextColor(-1);
        quaVar2.setWidthWrapContent(true);
        quaVar2.setTypeface(bm.o());
        quaVar2.setTextSize(14);
        rp0 rp0Var = new rp0(this, context, iwbVar);
        this.c = rp0Var;
        rp0Var.setWillNotDraw(false);
        rp0Var.addView(quaVar2, k1f.e(-2, -2, 17));
        addView(rp0Var, k1f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}

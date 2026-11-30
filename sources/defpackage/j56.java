package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class j56 extends FrameLayout {
    public final ImageView a;
    public final qoa b;
    public final jo0 c;
    public final qoa d;
    public i56 e;
    public h56 f;

    public j56(o56 o56Var, Context context, kqb kqbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = o56.R2;
        int i3 = o56Var.u0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        nrb.s(imageView, pqb.Ck, kqbVar, PorterDuff.Mode.SRC_IN);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, que.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        qoaVar.setWidthWrapContent(true);
        nrb.W(qoaVar, pqb.j5, kqbVar);
        qoaVar.setTextSize(14);
        boolean z = sc6.a0;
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
        addView(qoaVar, que.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        qoa qoaVar2 = new qoa(context);
        this.d = qoaVar2;
        qoaVar2.setTextColor(-1);
        qoaVar2.setWidthWrapContent(true);
        qoaVar2.setTypeface(gl.o());
        qoaVar2.setTextSize(14);
        jo0 jo0Var = new jo0(this, context, kqbVar);
        this.c = jo0Var;
        jo0Var.setWillNotDraw(false);
        jo0Var.addView(qoaVar2, que.e(-2, -2, 17));
        addView(jo0Var, que.c(-1.0f, -1));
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

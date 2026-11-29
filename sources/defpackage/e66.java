package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class e66 extends FrameLayout {
    public final ImageView a;
    public final yoa b;
    public final jp0 c;
    public final yoa d;
    public d66 e;
    public c66 f;

    public e66(j66 j66Var, Context context, wqb wqbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2 = j66.R2;
        int i3 = j66Var.u0;
        setPadding(i3, 0, i3, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        asb.s(imageView, brb.Ck, wqbVar, PorterDuff.Mode.SRC_IN);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, dve.d(24, 24.0f, i | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        yoaVar.setWidthWrapContent(true);
        asb.W(yoaVar, brb.j5, wqbVar);
        yoaVar.setTextSize(14);
        boolean z = nd6.a0;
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
        addView(yoaVar, dve.d(-2, -2.0f, i4, f, 0.0f, f2, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.d = yoaVar2;
        yoaVar2.setTextColor(-1);
        yoaVar2.setWidthWrapContent(true);
        yoaVar2.setTypeface(hm.o());
        yoaVar2.setTextSize(14);
        jp0 jp0Var = new jp0(this, context, wqbVar);
        this.c = jp0Var;
        jp0Var.setWillNotDraw(false);
        jp0Var.addView(yoaVar2, dve.e(-2, -2, 17));
        addView(jp0Var, dve.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.f != null) {
            f = 49.0f;
        } else {
            f = 36.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(f), 1073741824));
    }
}

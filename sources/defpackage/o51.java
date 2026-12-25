package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class o51 extends p41 {
    public final yi9 a;
    public final kp b;
    public final kp c;

    public o51(Context context, z6c z6cVar) {
        super(context, z6cVar);
        int i = d7c.qj;
        getThemedColor(i);
        setBackground(getThemedColor(d7c.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, eff.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(d7c.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        kp kpVar = new kp(context, true, true, true);
        this.b = kpVar;
        kpVar.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        f8c.U(kpVar, i, z6cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        kpVar.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar, eff.o(-1, 20));
        kp kpVar2 = new kp(context, true, true, true);
        this.c = kpVar2;
        kpVar2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        f8c.U(kpVar2, i, z6cVar);
        kpVar2.setTypeface(Typeface.SANS_SERIF);
        kpVar2.setTextSize(cn.M(13.0f));
        kpVar2.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar2, eff.o(-1, 18));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}

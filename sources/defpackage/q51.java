package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class q51 extends r41 {
    public final yj9 a;
    public final kp b;
    public final kp c;

    public q51(Context context, h8c h8cVar) {
        super(context, h8cVar);
        int i = l8c.qj;
        getThemedColor(i);
        setBackground(getThemedColor(l8c.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, mgf.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(l8c.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        kp kpVar = new kp(context, true, true, true);
        this.b = kpVar;
        kpVar.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        n9c.U(kpVar, i, h8cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        kpVar.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar, mgf.o(-1, 20));
        kp kpVar2 = new kp(context, true, true, true);
        this.c = kpVar2;
        kpVar2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        n9c.U(kpVar2, i, h8cVar);
        kpVar2.setTypeface(Typeface.SANS_SERIF);
        kpVar2.setTextSize(cn.M(13.0f));
        kpVar2.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar2, mgf.o(-1, 18));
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

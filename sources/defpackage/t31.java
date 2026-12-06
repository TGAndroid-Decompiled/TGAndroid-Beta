package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t31 extends u21 {
    public final g99 a;
    public final ao b;
    public final ao c;

    public t31(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i = svb.wj;
        getThemedColor(i);
        setBackground(getThemedColor(svb.uj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, n0f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(svb.vj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ao aoVar = new ao(context, true, true, true);
        this.b = aoVar;
        aoVar.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        qwb.U(aoVar, i, nvbVar);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setTypeface(ul.o());
        aoVar.setEllipsizeByGradient(true);
        linearLayout.addView(aoVar, n0f.o(-1, 20));
        ao aoVar2 = new ao(context, true, true, true);
        this.c = aoVar2;
        aoVar2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        qwb.U(aoVar2, i, nvbVar);
        aoVar2.setTypeface(Typeface.SANS_SERIF);
        aoVar2.setTextSize(ul.M(13.0f));
        aoVar2.setEllipsizeByGradient(true);
        linearLayout.addView(aoVar2, n0f.o(-1, 18));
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

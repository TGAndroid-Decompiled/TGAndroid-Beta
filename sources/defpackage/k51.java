package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class k51 extends l41 {
    public final tj9 a;
    public final ip b;
    public final ip c;

    public k51(Context context, krd krdVar) {
        super(context, krdVar);
        int i = ord.qj;
        getThemedColor(i);
        setBackground(getThemedColor(ord.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, tzg.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(ord.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ip ipVar = new ip(context, true, true, true);
        this.b = ipVar;
        ipVar.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        qsd.U(ipVar, i, krdVar);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        ipVar.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar, tzg.o(-1, 20));
        ip ipVar2 = new ip(context, true, true, true);
        this.c = ipVar2;
        ipVar2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        qsd.U(ipVar2, i, krdVar);
        ipVar2.setTypeface(Typeface.SANS_SERIF);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar2, tzg.o(-1, 18));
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

package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class p31 extends q21 {
    public final t49 a;
    public final jo b;
    public final jo c;

    public p31(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i = brb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(brb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, dve.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(brb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        jo joVar = new jo(context, true, true, true);
        this.b = joVar;
        joVar.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        asb.U(joVar, i, wqbVar);
        joVar.setTextSize(hm.L(14.0f));
        joVar.setTypeface(hm.o());
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, dve.o(-1, 20));
        jo joVar2 = new jo(context, true, true, true);
        this.c = joVar2;
        joVar2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        asb.U(joVar2, i, wqbVar);
        joVar2.setTypeface(Typeface.SANS_SERIF);
        joVar2.setTextSize(hm.L(13.0f));
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, dve.o(-1, 18));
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

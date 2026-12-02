package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class n31 extends o21 {
    public final o79 a;
    public final un b;
    public final un c;

    public n31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = xtb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(xtb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, tye.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(xtb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        un unVar = new un(context, true, true, true);
        this.b = unVar;
        unVar.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        vub.U(unVar, i, stbVar);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setTypeface(ol.o());
        unVar.setEllipsizeByGradient(true);
        linearLayout.addView(unVar, tye.o(-1, 20));
        un unVar2 = new un(context, true, true, true);
        this.c = unVar2;
        unVar2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        vub.U(unVar2, i, stbVar);
        unVar2.setTypeface(Typeface.SANS_SERIF);
        unVar2.setTextSize(ol.M(13.0f));
        unVar2.setEllipsizeByGradient(true);
        linearLayout.addView(unVar2, tye.o(-1, 18));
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

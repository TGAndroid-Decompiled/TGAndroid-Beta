package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class o31 extends p21 {
    public final o79 a;
    public final vn b;
    public final vn c;

    public o31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = wtb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(wtb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, sye.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(wtb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        vn vnVar = new vn(context, true, true, true);
        this.b = vnVar;
        vnVar.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        uub.U(vnVar, i, stbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        vnVar.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar, sye.o(-1, 20));
        vn vnVar2 = new vn(context, true, true, true);
        this.c = vnVar2;
        vnVar2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        uub.U(vnVar2, i, stbVar);
        vnVar2.setTypeface(Typeface.SANS_SERIF);
        vnVar2.setTextSize(pl.M(13.0f));
        vnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar2, sye.o(-1, 18));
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

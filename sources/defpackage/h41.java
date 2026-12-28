package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class h41 extends j31 {
    public final sa9 a;
    public final vo b;
    public final vo c;

    public h41(Context context, wie wieVar) {
        super(context, wieVar);
        int i = aje.qj;
        getThemedColor(i);
        setBackground(getThemedColor(aje.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, nqh.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(aje.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        vo voVar = new vo(context, true, true, true);
        this.b = voVar;
        voVar.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        cke.U(voVar, i, wieVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        voVar.setEllipsizeByGradient(true);
        linearLayout.addView(voVar, nqh.o(-1, 20));
        vo voVar2 = new vo(context, true, true, true);
        this.c = voVar2;
        voVar2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        cke.U(voVar2, i, wieVar);
        voVar2.setTypeface(Typeface.SANS_SERIF);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setEllipsizeByGradient(true);
        linearLayout.addView(voVar2, nqh.o(-1, 18));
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

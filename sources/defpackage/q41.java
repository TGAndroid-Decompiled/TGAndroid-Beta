package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class q41 extends r31 {
    public final ei9 a;
    public final ko b;
    public final ko c;

    public q41(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i = j6c.qj;
        getThemedColor(i);
        setBackground(getThemedColor(j6c.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, zdf.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(j6c.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ko koVar = new ko(context, true, true, true);
        this.b = koVar;
        koVar.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        m7c.U(koVar, i, f6cVar);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setTypeface(cm.o());
        koVar.setEllipsizeByGradient(true);
        linearLayout.addView(koVar, zdf.o(-1, 20));
        ko koVar2 = new ko(context, true, true, true);
        this.c = koVar2;
        koVar2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        m7c.U(koVar2, i, f6cVar);
        koVar2.setTypeface(Typeface.SANS_SERIF);
        koVar2.setTextSize(cm.M(13.0f));
        koVar2.setEllipsizeByGradient(true);
        linearLayout.addView(koVar2, zdf.o(-1, 18));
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

package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class v31 extends w21 {
    public final fd9 a;
    public final jo b;
    public final jo c;

    public v31(Context context, k0c k0cVar) {
        super(context, k0cVar);
        int i = p0c.qj;
        getThemedColor(i);
        setBackground(getThemedColor(p0c.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, n6f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(p0c.pj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n6f.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        jo joVar = new jo(context, true, true, true);
        this.b = joVar;
        joVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        r1c.U(joVar, i, k0cVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, n6f.o(-1, 20));
        jo joVar2 = new jo(context, true, true, true);
        this.c = joVar2;
        joVar2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        r1c.U(joVar2, i, k0cVar);
        joVar2.setTypeface(Typeface.SANS_SERIF);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, n6f.o(-1, 18));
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

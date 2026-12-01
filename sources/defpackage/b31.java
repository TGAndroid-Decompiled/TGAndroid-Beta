package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class b31 extends c21 {
    public final u69 a;
    public final hn b;
    public final hn c;

    public b31(Context context, ysb ysbVar) {
        super(context, ysbVar);
        int i = ctb.yj;
        getThemedColor(i);
        setBackground(getThemedColor(ctb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, uxe.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        getThemedColor(ctb.xj);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.i(-1.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        hn hnVar = new hn(context, true, true, true);
        this.b = hnVar;
        hnVar.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        aub.U(hnVar, i, ysbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        hnVar.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar, uxe.o(-1, 20));
        hn hnVar2 = new hn(context, true, true, true);
        this.c = hnVar2;
        hnVar2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        aub.U(hnVar2, i, ysbVar);
        hnVar2.setTypeface(Typeface.SANS_SERIF);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar2, uxe.o(-1, 18));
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

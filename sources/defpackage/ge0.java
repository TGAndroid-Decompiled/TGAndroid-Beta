package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ge0 extends FrameLayout {
    public final fe0 a;
    public boolean b;
    public boolean c;
    public qic d;

    public ge0(Activity activity, stb stbVar) {
        super(activity);
        int w0;
        fe0 fe0Var = new fe0(this, activity);
        this.a = fe0Var;
        fe0Var.setHapticFeedbackEnabled(true);
        fe0Var.setImageResource(2131232759);
        vub.s(fe0Var, xtb.Jf, stbVar, PorterDuff.Mode.MULTIPLY);
        fe0Var.setScaleType(ImageView.ScaleType.CENTER);
        fe0Var.setContentDescription(pf6.M0(2131754916, null));
        fe0Var.setFocusable(true);
        fe0Var.setOnClickListener(new v10((byte) 1));
        addView(fe0Var, tye.e(36, 36, 17));
        int w02 = xtb.w0(null, xtb.i6, false);
        int M = ol.M(36.0f);
        int i = xtb.d6;
        if (stbVar != null) {
            w0 = stbVar.i(i);
        } else {
            w0 = xtb.w0(null, i, false);
        }
        eg0 h0 = xtb.h0(M, w0, w02);
        rub M2 = vub.M(i);
        fe0Var.setBackground(h0);
        vub.j(fe0Var, h0, M2, null, stbVar);
        fe0Var.setOutlineProvider(new ns9(18));
        fe0Var.setElevation(ol.M(1.0f));
        fe0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(42.0f), 1073741824));
    }

    public void setOnBackspace(qic qicVar) {
        this.d = qicVar;
    }
}

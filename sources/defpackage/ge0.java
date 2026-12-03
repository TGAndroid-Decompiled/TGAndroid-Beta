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
    public pic d;

    public ge0(Activity activity, rtb rtbVar) {
        super(activity);
        int w0;
        fe0 fe0Var = new fe0(this, activity);
        this.a = fe0Var;
        fe0Var.setHapticFeedbackEnabled(true);
        fe0Var.setImageResource(2131232759);
        uub.s(fe0Var, wtb.Jf, rtbVar, PorterDuff.Mode.MULTIPLY);
        fe0Var.setScaleType(ImageView.ScaleType.CENTER);
        fe0Var.setContentDescription(of6.M0(2131754916, null));
        fe0Var.setFocusable(true);
        fe0Var.setOnClickListener(new v10((byte) 1));
        addView(fe0Var, sye.e(36, 36, 17));
        int w02 = wtb.w0(null, wtb.i6, false);
        int M = ol.M(36.0f);
        int i = wtb.d6;
        if (rtbVar != null) {
            w0 = rtbVar.i(i);
        } else {
            w0 = wtb.w0(null, i, false);
        }
        eg0 h0 = wtb.h0(M, w0, w02);
        qub M2 = uub.M(i);
        fe0Var.setBackground(h0);
        uub.j(fe0Var, h0, M2, null, rtbVar);
        fe0Var.setOutlineProvider(new ms9(18));
        fe0Var.setElevation(ol.M(1.0f));
        fe0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(42.0f), 1073741824));
    }

    public void setOnBackspace(pic picVar) {
        this.d = picVar;
    }
}

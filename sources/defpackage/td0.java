package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class td0 extends FrameLayout {
    public final sd0 a;
    public boolean b;
    public boolean c;
    public shc d;

    public td0(Activity activity, ysb ysbVar) {
        super(activity);
        int w0;
        sd0 sd0Var = new sd0(this, activity);
        this.a = sd0Var;
        sd0Var.setHapticFeedbackEnabled(true);
        sd0Var.setImageResource(2131232758);
        aub.s(sd0Var, ctb.Jf, ysbVar, PorterDuff.Mode.MULTIPLY);
        sd0Var.setScaleType(ImageView.ScaleType.CENTER);
        sd0Var.setContentDescription(ve6.M0(2131754916, null));
        sd0Var.setFocusable(true);
        sd0Var.setOnClickListener(new i10((byte) 1));
        addView(sd0Var, uxe.e(36, 36, 17));
        int w02 = ctb.w0(null, ctb.i6, false);
        int M = gl.M(36.0f);
        int i = ctb.d6;
        if (ysbVar != null) {
            w0 = ysbVar.i(i);
        } else {
            w0 = ctb.w0(null, i, false);
        }
        rf0 h0 = ctb.h0(M, w0, w02);
        wtb M2 = aub.M(i);
        sd0Var.setBackground(h0);
        aub.j(sd0Var, h0, M2, null, ysbVar);
        sd0Var.setOutlineProvider(new vr9(18));
        sd0Var.setElevation(gl.M(1.0f));
        sd0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), 1073741824));
    }

    public void setOnBackspace(shc shcVar) {
        this.d = shcVar;
    }
}

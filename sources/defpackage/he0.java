package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class he0 extends FrameLayout {
    public final ge0 a;
    public boolean b;
    public boolean c;
    public qic d;

    public he0(Activity activity, stb stbVar) {
        super(activity);
        int w0;
        ge0 ge0Var = new ge0(this, activity);
        this.a = ge0Var;
        ge0Var.setHapticFeedbackEnabled(true);
        ge0Var.setImageResource(2131232759);
        uub.s(ge0Var, wtb.Jf, stbVar, PorterDuff.Mode.MULTIPLY);
        ge0Var.setScaleType(ImageView.ScaleType.CENTER);
        ge0Var.setContentDescription(qf6.M0(2131754916, null));
        ge0Var.setFocusable(true);
        ge0Var.setOnClickListener(new w10((byte) 1));
        addView(ge0Var, sye.e(36, 36, 17));
        int w02 = wtb.w0(null, wtb.i6, false);
        int M = pl.M(36.0f);
        int i = wtb.d6;
        if (stbVar != null) {
            w0 = stbVar.i(i);
        } else {
            w0 = wtb.w0(null, i, false);
        }
        fg0 h0 = wtb.h0(M, w0, w02);
        qub M2 = uub.M(i);
        ge0Var.setBackground(h0);
        uub.j(ge0Var, h0, M2, null, stbVar);
        ge0Var.setOutlineProvider(new ns9(18));
        ge0Var.setElevation(pl.M(1.0f));
        ge0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), 1073741824));
    }

    public void setOnBackspace(qic qicVar) {
        this.d = qicVar;
    }
}

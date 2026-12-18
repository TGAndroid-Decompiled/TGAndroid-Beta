package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class df0 extends FrameLayout {
    public final cf0 a;
    public boolean b;
    public boolean c;
    public yvc d;

    public df0(Activity activity, f6c f6cVar) {
        super(activity);
        int v0;
        cf0 cf0Var = new cf0(this, activity);
        this.a = cf0Var;
        cf0Var.setHapticFeedbackEnabled(true);
        cf0Var.setImageResource(2131232770);
        m7c.s(cf0Var, j6c.Df, f6cVar, PorterDuff.Mode.MULTIPLY);
        cf0Var.setScaleType(ImageView.ScaleType.CENTER);
        cf0Var.setContentDescription(on6.M0(2131754916, null));
        cf0Var.setFocusable(true);
        cf0Var.setOnClickListener(new p20((byte) 1));
        addView(cf0Var, zdf.e(36, 36, 17));
        int v02 = j6c.v0(null, j6c.c6, false);
        int M = cm.M(36.0f);
        int i = j6c.X5;
        if (f6cVar != null) {
            v0 = f6cVar.i(i);
        } else {
            v0 = j6c.v0(null, i, false);
        }
        w2a f0 = j6c.f0(M, v0, v02);
        i7c M2 = m7c.M(i);
        cf0Var.setBackground(f0);
        m7c.j(cf0Var, f0, M2, null, f6cVar);
        cf0Var.setOutlineProvider(new a3a(18));
        cf0Var.setElevation(cm.M(1.0f));
        cf0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(42.0f), 1073741824));
    }

    public void setOnBackspace(yvc yvcVar) {
        this.d = yvcVar;
    }
}

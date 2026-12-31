package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class cf0 extends FrameLayout {
    public final bf0 a;
    public boolean b;
    public boolean c;
    public yjf d;

    public cf0(Activity activity, wue wueVar) {
        super(activity);
        int v0;
        bf0 bf0Var = new bf0(this, activity);
        this.a = bf0Var;
        bf0Var.setHapticFeedbackEnabled(true);
        bf0Var.setImageResource(2131232771);
        bwe.s(bf0Var, ave.Df, wueVar, PorterDuff.Mode.MULTIPLY);
        bf0Var.setScaleType(ImageView.ScaleType.CENTER);
        bf0Var.setContentDescription(rf6.M0(2131754916, null));
        bf0Var.setFocusable(true);
        bf0Var.setOnClickListener(new u20((byte) 1));
        addView(bf0Var, g2i.e(36, 36, 17));
        int v02 = ave.v0(null, ave.c6, false);
        int M = pm.M(36.0f);
        int i = ave.X5;
        if (wueVar != null) {
            v0 = wueVar.h(i);
        } else {
            v0 = ave.v0(null, i, false);
        }
        rq9 g0 = ave.g0(M, v0, v02);
        xve M2 = bwe.M(i);
        bf0Var.setBackground(g0);
        bwe.j(bf0Var, g0, M2, null, wueVar);
        bf0Var.setOutlineProvider(new vq9(18));
        bf0Var.setElevation(pm.M(1.0f));
        bf0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), 1073741824));
    }

    public void setOnBackspace(yjf yjfVar) {
        this.d = yjfVar;
    }
}

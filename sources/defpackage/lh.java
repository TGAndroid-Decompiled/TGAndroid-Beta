package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class lh implements View.OnClickListener {
    public final byte a;
    public final ry0 b;

    public lh(ry0 ry0Var, byte b) {
        this.a = b;
        this.b = ry0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                ry0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = ry0Var.v0;
                if (!ry0Var.I) {
                    ry0Var.I = true;
                    AnimatorSet animatorSet = ry0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        ry0Var.y0 = null;
                    }
                    ry0Var.z0 = (byte) 2;
                    ry0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ry0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(bm.n, ry0Var.J())) + bm.M(10.0f) + ry0Var.L() + ry0Var.e);
                    ofFloat.addUpdateListener(new fy0(ry0Var, (byte) 5));
                    ry0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(ry0Var.Y, to.d, 0));
                    AnimatorSet animatorSet2 = ry0Var.y0;
                    if (ry0Var.W == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    ry0Var.y0.setInterpolator(a73.g);
                    ry0Var.y0.addListener(new eo(ry0Var, intValue, (byte) 2));
                    xw7.e().k(101, 512);
                    ry0Var.y0.start();
                    if (ry0Var.W == 4 && (num = ry0Var.X) != null) {
                        int currentTextColor = ((ly0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((ly0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new fy0(ry0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        a73 a73Var = a73.f;
                        ofArgb.setInterpolator(a73Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new hy0(ry0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(a73Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ry0Var.dismiss();
                return;
            case 3:
                ry0Var.dismiss();
                return;
            case 4:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    ry0Var.dismiss();
                    return;
                }
                return;
            case 5:
                ry0Var.dismiss();
                return;
            case 6:
                ry0Var.dismiss();
                return;
            case 7:
                ry0Var.dismiss();
                return;
            case 8:
                ry0Var.dismiss();
                return;
            default:
                ry0Var.dismiss();
                return;
        }
    }
}

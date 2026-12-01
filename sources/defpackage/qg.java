package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class qg implements View.OnClickListener {
    public final byte a;
    public final yx0 b;

    public qg(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                yx0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = yx0Var.v0;
                if (!yx0Var.I) {
                    yx0Var.I = true;
                    AnimatorSet animatorSet = yx0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        yx0Var.y0 = null;
                    }
                    yx0Var.z0 = (byte) 2;
                    yx0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yx0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(gl.n, yx0Var.K())) + gl.M(10.0f) + yx0Var.L() + yx0Var.e);
                    ofFloat.addUpdateListener(new mx0(yx0Var, (byte) 5));
                    yx0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(yx0Var.Y, rn.d, 0));
                    AnimatorSet animatorSet2 = yx0Var.y0;
                    if (yx0Var.W == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    yx0Var.y0.setInterpolator(q53.g);
                    yx0Var.y0.addListener(new cn(yx0Var, intValue, (byte) 2));
                    or7.e().k(99, 512);
                    yx0Var.y0.start();
                    if (yx0Var.W == 4 && (num = yx0Var.X) != null) {
                        int currentTextColor = ((sx0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((sx0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new mx0(yx0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        q53 q53Var = q53.f;
                        ofArgb.setInterpolator(q53Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new ox0(yx0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(q53Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                yx0Var.dismiss();
                return;
            case 3:
                yx0Var.dismiss();
                return;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    yx0Var.dismiss();
                    return;
                }
                return;
            case 5:
                yx0Var.dismiss();
                return;
            case 6:
                yx0Var.dismiss();
                return;
            case 7:
                yx0Var.dismiss();
                return;
            case 8:
                yx0Var.dismiss();
                return;
            default:
                yx0Var.dismiss();
                return;
        }
    }
}

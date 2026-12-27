package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class li implements View.OnClickListener {
    public final byte a;
    public final d01 b;

    public li(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = d01Var.y0;
                if (!d01Var.L) {
                    d01Var.L = true;
                    AnimatorSet animatorSet = d01Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        d01Var.B0 = null;
                    }
                    d01Var.C0 = (byte) 2;
                    d01Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d01Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(an.n, d01Var.I())) + an.M(10.0f) + d01Var.K() + d01Var.e);
                    ofFloat.addUpdateListener(new rz0(d01Var, (byte) 5));
                    d01Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(d01Var.b0, sp.d, 0));
                    AnimatorSet animatorSet2 = d01Var.B0;
                    if (d01Var.Z == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    d01Var.B0.setInterpolator(d93.g);
                    d01Var.B0.addListener(new dp(d01Var, intValue, (byte) 2));
                    e38.e().k(101, 512);
                    d01Var.B0.start();
                    if (d01Var.Z == 4 && (num = d01Var.a0) != null) {
                        int currentTextColor = ((xz0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((xz0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new rz0(d01Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        d93 d93Var = d93.f;
                        ofArgb.setInterpolator(d93Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new tz0(d01Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(d93Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                d01Var.dismiss();
                return;
            case 3:
                d01Var.dismiss();
                return;
            case 4:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    d01Var.dismiss();
                    return;
                }
                return;
            case 5:
                d01Var.dismiss();
                return;
            case 6:
                d01Var.dismiss();
                return;
            case 7:
                d01Var.dismiss();
                return;
            case 8:
                d01Var.dismiss();
                return;
            default:
                d01Var.dismiss();
                return;
        }
    }
}

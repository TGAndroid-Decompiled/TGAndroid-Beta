package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class mi implements View.OnClickListener {
    public final byte a;
    public final i01 b;

    public mi(i01 i01Var, byte b) {
        this.a = b;
        this.b = i01Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                i01Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = i01Var.y0;
                if (!i01Var.L) {
                    i01Var.L = true;
                    AnimatorSet animatorSet = i01Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        i01Var.B0 = null;
                    }
                    i01Var.C0 = (byte) 2;
                    i01Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i01Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(cn.n, i01Var.J())) + cn.M(10.0f) + i01Var.L() + i01Var.e);
                    ofFloat.addUpdateListener(new wz0(i01Var, (byte) 5));
                    i01Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(i01Var.b0, up.d, 0));
                    AnimatorSet animatorSet2 = i01Var.B0;
                    if (i01Var.Z == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    i01Var.B0.setInterpolator(m93.g);
                    i01Var.B0.addListener(new fp(i01Var, intValue, (byte) 2));
                    j38.e().k(101, 512);
                    i01Var.B0.start();
                    if (i01Var.Z == 4 && (num = i01Var.a0) != null) {
                        int currentTextColor = ((c01) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((c01) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new wz0(i01Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        m93 m93Var = m93.f;
                        ofArgb.setInterpolator(m93Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new yz0(i01Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(m93Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                i01Var.dismiss();
                return;
            case 3:
                i01Var.dismiss();
                return;
            case 4:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    i01Var.dismiss();
                    return;
                }
                return;
            case 5:
                i01Var.dismiss();
                return;
            case 6:
                i01Var.dismiss();
                return;
            case 7:
                i01Var.dismiss();
                return;
            case 8:
                i01Var.dismiss();
                return;
            default:
                i01Var.dismiss();
                return;
        }
    }
}

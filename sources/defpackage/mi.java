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
    public final h01 b;

    public mi(h01 h01Var, byte b) {
        this.a = b;
        this.b = h01Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                h01Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = h01Var.y0;
                if (!h01Var.L) {
                    h01Var.L = true;
                    AnimatorSet animatorSet = h01Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        h01Var.B0 = null;
                    }
                    h01Var.C0 = (byte) 2;
                    h01Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(h01Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(cn.n, h01Var.J())) + cn.M(10.0f) + h01Var.L() + h01Var.e);
                    ofFloat.addUpdateListener(new vz0(h01Var, (byte) 5));
                    h01Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(h01Var.b0, up.d, 0));
                    AnimatorSet animatorSet2 = h01Var.B0;
                    if (h01Var.Z == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    h01Var.B0.setInterpolator(k93.g);
                    h01Var.B0.addListener(new fp(h01Var, intValue, (byte) 2));
                    v28.e().k(101, 512);
                    h01Var.B0.start();
                    if (h01Var.Z == 4 && (num = h01Var.a0) != null) {
                        int currentTextColor = ((b01) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((b01) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new vz0(h01Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        k93 k93Var = k93.f;
                        ofArgb.setInterpolator(k93Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new xz0(h01Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(k93Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                h01Var.dismiss();
                return;
            case 3:
                h01Var.dismiss();
                return;
            case 4:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    h01Var.dismiss();
                    return;
                }
                return;
            case 5:
                h01Var.dismiss();
                return;
            case 6:
                h01Var.dismiss();
                return;
            case 7:
                h01Var.dismiss();
                return;
            case 8:
                h01Var.dismiss();
                return;
            default:
                h01Var.dismiss();
                return;
        }
    }
}

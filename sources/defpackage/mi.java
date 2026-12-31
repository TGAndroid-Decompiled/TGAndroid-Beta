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
    public final sy0 b;

    public mi(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = sy0Var.y0;
                if (!sy0Var.L) {
                    sy0Var.L = true;
                    AnimatorSet animatorSet = sy0Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        sy0Var.B0 = null;
                    }
                    sy0Var.C0 = (byte) 2;
                    sy0Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sy0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(pm.n, sy0Var.I())) + pm.M(10.0f) + sy0Var.K() + sy0Var.e);
                    ofFloat.addUpdateListener(new gy0(sy0Var, (byte) 5));
                    sy0Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(sy0Var.b0, hp.d, 0));
                    AnimatorSet animatorSet2 = sy0Var.B0;
                    if (sy0Var.Z == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    sy0Var.B0.setInterpolator(t43.g);
                    sy0Var.B0.addListener(new so(sy0Var, intValue, (byte) 2));
                    ws7.e().k(101, 512);
                    sy0Var.B0.start();
                    if (sy0Var.Z == 4 && (num = sy0Var.a0) != null) {
                        int currentTextColor = ((my0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((my0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new gy0(sy0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        t43 t43Var = t43.f;
                        ofArgb.setInterpolator(t43Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new iy0(sy0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(t43Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                sy0Var.dismiss();
                return;
            case 3:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    sy0Var.dismiss();
                    return;
                }
                return;
            case 4:
                sy0Var.dismiss();
                return;
            case 5:
                sy0Var.dismiss();
                return;
            case 6:
                sy0Var.dismiss();
                return;
            case 7:
                sy0Var.dismiss();
                return;
            default:
                sy0Var.dismiss();
                return;
        }
    }
}

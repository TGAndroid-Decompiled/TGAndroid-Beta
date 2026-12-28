package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ki implements View.OnClickListener {
    public final byte a;
    public final dz0 b;

    public ki(dz0 dz0Var, byte b) {
        this.a = b;
        this.b = dz0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                dz0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = dz0Var.y0;
                if (!dz0Var.L) {
                    dz0Var.L = true;
                    AnimatorSet animatorSet = dz0Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        dz0Var.B0 = null;
                    }
                    dz0Var.C0 = (byte) 2;
                    dz0Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dz0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(nm.n, dz0Var.J())) + nm.M(10.0f) + dz0Var.L() + dz0Var.e);
                    ofFloat.addUpdateListener(new ry0(dz0Var, (byte) 5));
                    dz0Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(dz0Var.b0, fp.d, 0));
                    AnimatorSet animatorSet2 = dz0Var.B0;
                    if (dz0Var.Z == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    dz0Var.B0.setInterpolator(h63.g);
                    dz0Var.B0.addListener(new qo(dz0Var, intValue, (byte) 2));
                    yv7.e().k(101, 512);
                    dz0Var.B0.start();
                    if (dz0Var.Z == 4 && (num = dz0Var.a0) != null) {
                        int currentTextColor = ((xy0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((xy0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new ry0(dz0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        h63 h63Var = h63.f;
                        ofArgb.setInterpolator(h63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new ty0(dz0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(h63Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                dz0Var.dismiss();
                return;
            case 3:
                dz0Var.dismiss();
                return;
            case 4:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    dz0Var.dismiss();
                    return;
                }
                return;
            case 5:
                dz0Var.dismiss();
                return;
            case 6:
                dz0Var.dismiss();
                return;
            case 7:
                dz0Var.dismiss();
                return;
            case 8:
                dz0Var.dismiss();
                return;
            default:
                dz0Var.dismiss();
                return;
        }
    }
}

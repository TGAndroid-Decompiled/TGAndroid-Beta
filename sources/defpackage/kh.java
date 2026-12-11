package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class kh implements View.OnClickListener {
    public final byte a;
    public final vy0 b;

    public kh(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                vy0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = vy0Var.v0;
                if (!vy0Var.I) {
                    vy0Var.I = true;
                    AnimatorSet animatorSet = vy0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        vy0Var.y0 = null;
                    }
                    vy0Var.z0 = (byte) 2;
                    vy0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vy0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(am.n, vy0Var.K())) + am.M(10.0f) + vy0Var.L() + vy0Var.e);
                    ofFloat.addUpdateListener(new jy0(vy0Var, (byte) 5));
                    vy0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(vy0Var.Y, so.d, 0));
                    AnimatorSet animatorSet2 = vy0Var.y0;
                    if (vy0Var.W == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    vy0Var.y0.setInterpolator(r63.g);
                    vy0Var.y0.addListener(new co(vy0Var, intValue, (byte) 2));
                    ru7.e().k(101, 512);
                    vy0Var.y0.start();
                    if (vy0Var.W == 4 && (num = vy0Var.X) != null) {
                        int currentTextColor = ((py0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((py0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new jy0(vy0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        r63 r63Var = r63.f;
                        ofArgb.setInterpolator(r63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new ly0(vy0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(r63Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                vy0Var.dismiss();
                return;
            case 3:
                vy0Var.dismiss();
                return;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    vy0Var.dismiss();
                    return;
                }
                return;
            case 5:
                vy0Var.dismiss();
                return;
            case 6:
                vy0Var.dismiss();
                return;
            case 7:
                vy0Var.dismiss();
                return;
            case 8:
                vy0Var.dismiss();
                return;
            default:
                vy0Var.dismiss();
                return;
        }
    }
}

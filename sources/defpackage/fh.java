package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class fh implements View.OnClickListener {
    public final byte a;
    public final qy0 b;

    public fh(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        Integer num;
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                qy0Var.dismiss();
                return;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = qy0Var.v0;
                if (!qy0Var.I) {
                    qy0Var.I = true;
                    AnimatorSet animatorSet = qy0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        qy0Var.y0 = null;
                    }
                    qy0Var.z0 = (byte) 2;
                    qy0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qy0Var.b, View.TRANSLATION_Y, Math.max(0, Math.min(ul.n, qy0Var.K())) + ul.M(10.0f) + qy0Var.L() + qy0Var.e);
                    ofFloat.addUpdateListener(new ey0(qy0Var, (byte) 5));
                    qy0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(qy0Var.Y, lo.d, 0));
                    AnimatorSet animatorSet2 = qy0Var.y0;
                    if (qy0Var.W == 4) {
                        j = 330;
                    } else {
                        j = 180;
                    }
                    animatorSet2.setDuration(j);
                    qy0Var.y0.setInterpolator(n63.g);
                    qy0Var.y0.addListener(new vn(qy0Var, intValue, (byte) 2));
                    yt7.e().k(101, 512);
                    qy0Var.y0.start();
                    if (qy0Var.W == 4 && (num = qy0Var.X) != null) {
                        int currentTextColor = ((ky0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((ky0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new ey0(qy0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        n63 n63Var = n63.f;
                        ofArgb.setInterpolator(n63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new gy0(qy0Var, intValue, (byte) 0));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(n63Var);
                        ofArgb2.start();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                qy0Var.dismiss();
                return;
            case 3:
                qy0Var.dismiss();
                return;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    qy0Var.dismiss();
                    return;
                }
                return;
            case 5:
                qy0Var.dismiss();
                return;
            case 6:
                qy0Var.dismiss();
                return;
            case 7:
                qy0Var.dismiss();
                return;
            case 8:
                qy0Var.dismiss();
                return;
            default:
                qy0Var.dismiss();
                return;
        }
    }
}

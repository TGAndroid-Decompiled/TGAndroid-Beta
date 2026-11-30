package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class ku2 extends pob {
    public final byte a0 = 0;
    public final Object b0;

    public ku2(mu2 mu2Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.b0 = mu2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = hl.M(21.0f);
                mu2 mu2Var = (mu2) obj;
                int measuredHeight = (getMeasuredHeight() - mu2Var.V.getMeasuredHeight()) / 2;
                de0 de0Var = mu2Var.V;
                de0Var.layout(M, measuredHeight, de0Var.getMeasuredWidth() + M, mu2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = hl.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((zq8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                de0 de0Var2 = privacyControlActivity.x0;
                de0Var2.layout(M2, measuredHeight3, de0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                mu2 mu2Var = (mu2) obj;
                mu2Var.V.measure(View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), 1073741824));
                mu2Var.V.setRoundRadius(hl.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((zq8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(hl.M(30.0f));
                return;
        }
    }

    public ku2(zq8 zq8Var, Activity activity) {
        super(activity);
        this.b0 = zq8Var;
    }
}

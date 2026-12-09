package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class gw2 extends gtb {
    public final byte a0 = 0;
    public final Object b0;

    public gw2(iw2 iw2Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.b0 = iw2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = bm.M(21.0f);
                iw2 iw2Var = (iw2) obj;
                int measuredHeight = (getMeasuredHeight() - iw2Var.V.getMeasuredHeight()) / 2;
                lf0 lf0Var = iw2Var.V;
                lf0Var.layout(M, measuredHeight, lf0Var.getMeasuredWidth() + M, iw2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = bm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((pv8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                lf0 lf0Var2 = privacyControlActivity.x0;
                lf0Var2.layout(M2, measuredHeight3, lf0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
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
                iw2 iw2Var = (iw2) obj;
                iw2Var.V.measure(View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), 1073741824));
                iw2Var.V.setRoundRadius(bm.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((pv8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(bm.M(30.0f));
                return;
        }
    }

    public gw2(pv8 pv8Var, Activity activity) {
        super(activity);
        this.b0 = pv8Var;
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class ew2 extends btb {
    public final byte b0 = 1;
    public final Object c0;

    public ew2(gw2 gw2Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.c0 = gw2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = am.M(21.0f);
                gw2 gw2Var = (gw2) obj;
                int measuredHeight = (getMeasuredHeight() - gw2Var.V.getMeasuredHeight()) / 2;
                lf0 lf0Var = gw2Var.V;
                lf0Var.layout(M, measuredHeight, lf0Var.getMeasuredWidth() + M, gw2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = am.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((gv8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                lf0 lf0Var2 = privacyControlActivity.x0;
                lf0Var2.layout(M2, measuredHeight3, lf0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                gw2 gw2Var = (gw2) obj;
                gw2Var.V.measure(View.MeasureSpec.makeMeasureSpec(am.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(30.0f), 1073741824));
                gw2Var.V.setRoundRadius(am.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((gv8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(am.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(am.M(30.0f));
                return;
        }
    }

    public ew2(gv8 gv8Var, Activity activity) {
        super(activity);
        this.c0 = gv8Var;
    }
}

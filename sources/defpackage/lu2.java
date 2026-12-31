package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class lu2 extends rre {
    public final byte e0 = 0;
    public final Object f0;

    public lu2(nu2 nu2Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.f0 = nu2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = pm.M(21.0f);
                nu2 nu2Var = (nu2) obj;
                int measuredHeight = (getMeasuredHeight() - nu2Var.Y.getMeasuredHeight()) / 2;
                wf0 wf0Var = nu2Var.Y;
                wf0Var.layout(M, measuredHeight, wf0Var.getMeasuredWidth() + M, nu2Var.Y.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = pm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                wf0 wf0Var2 = privacyControlActivity.A0;
                wf0Var2.layout(M2, measuredHeight3, wf0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                nu2 nu2Var = (nu2) obj;
                nu2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), 1073741824));
                nu2Var.Y.setRoundRadius(pm.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), 1073741824));
                privacyControlActivity.A0.setRoundRadius(pm.M(30.0f));
                return;
        }
    }

    public lu2(ts8 ts8Var, Activity activity) {
        super(activity);
        this.f0 = ts8Var;
    }
}

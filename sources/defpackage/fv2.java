package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class fv2 extends tnb {
    public final byte a0 = 0;
    public final Object b0;

    public fv2(hv2 hv2Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.b0 = hv2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int L = hm.L(21.0f);
                hv2 hv2Var = (hv2) obj;
                int measuredHeight = (getMeasuredHeight() - hv2Var.V.getMeasuredHeight()) / 2;
                df0 df0Var = hv2Var.V;
                df0Var.layout(L, measuredHeight, df0Var.getMeasuredWidth() + L, hv2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int L2 = hm.L(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((zp8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                df0 df0Var2 = privacyControlActivity.x0;
                df0Var2.layout(L2, measuredHeight3, df0Var2.getMeasuredWidth() + L2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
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
                hv2 hv2Var = (hv2) obj;
                hv2Var.V.measure(View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), 1073741824));
                hv2Var.V.setRoundRadius(hm.L(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((zp8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(hm.L(30.0f));
                return;
        }
    }

    public fv2(zp8 zp8Var, Activity activity) {
        super(activity);
        this.b0 = zp8Var;
    }
}

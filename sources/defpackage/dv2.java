package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class dv2 extends spb {
    public final byte a0 = 1;
    public final Object b0;

    public dv2(fv2 fv2Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.b0 = fv2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = gl.M(21.0f);
                fv2 fv2Var = (fv2) obj;
                int measuredHeight = (getMeasuredHeight() - fv2Var.V.getMeasuredHeight()) / 2;
                ne0 ne0Var = fv2Var.V;
                ne0Var.layout(M, measuredHeight, ne0Var.getMeasuredWidth() + M, fv2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = gl.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((as8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                ne0 ne0Var2 = privacyControlActivity.x0;
                ne0Var2.layout(M2, measuredHeight3, ne0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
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
                fv2 fv2Var = (fv2) obj;
                fv2Var.V.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824));
                fv2Var.V.setRoundRadius(gl.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((as8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(gl.M(30.0f));
                return;
        }
    }

    public dv2(as8 as8Var, Activity activity) {
        super(activity);
        this.b0 = as8Var;
    }
}

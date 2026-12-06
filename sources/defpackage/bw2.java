package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class bw2 extends ksb {
    public final byte a0 = 0;
    public final Object b0;

    public bw2(dw2 dw2Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.b0 = dw2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = ul.M(21.0f);
                dw2 dw2Var = (dw2) obj;
                int measuredHeight = (getMeasuredHeight() - dw2Var.V.getMeasuredHeight()) / 2;
                gf0 gf0Var = dw2Var.V;
                gf0Var.layout(M, measuredHeight, gf0Var.getMeasuredWidth() + M, dw2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = ul.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((ku8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                gf0 gf0Var2 = privacyControlActivity.x0;
                gf0Var2.layout(M2, measuredHeight3, gf0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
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
                dw2 dw2Var = (dw2) obj;
                dw2Var.V.measure(View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), 1073741824));
                dw2Var.V.setRoundRadius(ul.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((ku8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(ul.M(30.0f));
                return;
        }
    }

    public bw2(ku8 ku8Var, Activity activity) {
        super(activity);
        this.b0 = ku8Var;
    }
}

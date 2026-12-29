package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class aw2 extends pie {
    public final byte e0 = 0;
    public final Object f0;

    public aw2(cw2 cw2Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.f0 = cw2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = nm.M(21.0f);
                cw2 cw2Var = (cw2) obj;
                int measuredHeight = (getMeasuredHeight() - cw2Var.Y.getMeasuredHeight()) / 2;
                cg0 cg0Var = cw2Var.Y;
                cg0Var.layout(M, measuredHeight, cg0Var.getMeasuredWidth() + M, cw2Var.Y.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = nm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((sx8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                cg0 cg0Var2 = privacyControlActivity.A0;
                cg0Var2.layout(M2, measuredHeight3, cg0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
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
                cw2 cw2Var = (cw2) obj;
                cw2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), 1073741824));
                cw2Var.Y.setRoundRadius(nm.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((sx8) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), 1073741824));
                privacyControlActivity.A0.setRoundRadius(nm.M(30.0f));
                return;
        }
    }

    public aw2(sx8 sx8Var, Activity activity) {
        super(activity);
        this.f0 = sx8Var;
    }
}

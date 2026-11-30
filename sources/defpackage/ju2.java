package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.PrivacyControlActivity;
public final class ju2 extends hnb {
    public final byte a0 = 0;
    public final Object b0;

    public ju2(lu2 lu2Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.b0 = lu2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = gl.M(21.0f);
                lu2 lu2Var = (lu2) obj;
                int measuredHeight = (getMeasuredHeight() - lu2Var.V.getMeasuredHeight()) / 2;
                de0 de0Var = lu2Var.V;
                de0Var.layout(M, measuredHeight, de0Var.getMeasuredWidth() + M, lu2Var.V.getMeasuredHeight() + measuredHeight);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = gl.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((rp8) obj).d;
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
                lu2 lu2Var = (lu2) obj;
                lu2Var.V.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824));
                lu2Var.V.setRoundRadius(gl.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((rp8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), 1073741824));
                privacyControlActivity.x0.setRoundRadius(gl.M(30.0f));
                return;
        }
    }

    public ju2(rp8 rp8Var, Activity activity) {
        super(activity);
        this.b0 = rp8Var;
    }
}

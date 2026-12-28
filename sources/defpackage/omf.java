package defpackage;

import android.view.View;
import java.util.Locale;
public final class omf implements d8f {
    public final byte a;
    public final cof b;

    public omf(cof cofVar, byte b) {
        this.a = b;
        this.b = cofVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                cofVar.M0.setClickable(!bool.booleanValue());
                cofVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    cofVar.n0 = 1;
                    cofVar.A0.setPosition(1);
                    cofVar.A0.post(new kmf(cofVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                cofVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                t4f[] t4fVarArr = cofVar.C0;
                t4f t4fVar = t4fVarArr[1];
                if (t4fVar != null) {
                    cof.r1(t4fVar, true);
                    t4fVarArr[1].B0(0);
                    t4fVarArr[1].post(new kmf(cofVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (cofVar.L0 != floatValue) {
                    cofVar.L0 = floatValue;
                    float v = mq1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = cofVar.K0.getChildCount();
                        oje ojeVar = cofVar.K0;
                        if (i2 < childCount) {
                            View childAt = ojeVar.getChildAt(i2);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            ojeVar.setImportantForAccessibility(i);
                            cofVar.K0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                cofVar.P0((String) obj);
                return;
            default:
                qzc qzcVar = (qzc) obj;
                if (!cofVar.isFinished) {
                    if (qzcVar == null) {
                        nm.h3(new kmf(cofVar, (byte) 18));
                        return;
                    } else {
                        cofVar.presentFragment(new nrf(qzcVar));
                        return;
                    }
                }
                return;
        }
    }
}

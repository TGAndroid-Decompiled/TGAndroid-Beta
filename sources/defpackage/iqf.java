package defpackage;

import android.view.View;
import java.util.Locale;
public final class iqf implements ubf {
    public final byte a;
    public final wrf b;

    public iqf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                wrfVar.M0.setClickable(!bool.booleanValue());
                wrfVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    wrfVar.n0 = 1;
                    wrfVar.A0.setPosition(1);
                    wrfVar.A0.post(new eqf(wrfVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                wrfVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                l8f[] l8fVarArr = wrfVar.C0;
                l8f l8fVar = l8fVarArr[1];
                if (l8fVar != null) {
                    wrf.r1(l8fVar, true);
                    l8fVarArr[1].B0(0);
                    l8fVarArr[1].post(new eqf(wrfVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (wrfVar.L0 != floatValue) {
                    wrfVar.L0 = floatValue;
                    float v = oq1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = wrfVar.K0.getChildCount();
                        mme mmeVar = wrfVar.K0;
                        if (i2 < childCount) {
                            View childAt = mmeVar.getChildAt(i2);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            mmeVar.setImportantForAccessibility(i);
                            wrfVar.K0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                wrfVar.P0((String) obj);
                return;
            default:
                k2d k2dVar = (k2d) obj;
                if (!wrfVar.isFinished) {
                    if (k2dVar == null) {
                        nm.h3(new eqf(wrfVar, (byte) 18));
                        return;
                    } else {
                        wrfVar.presentFragment(new gvf(k2dVar));
                        return;
                    }
                }
                return;
        }
    }
}

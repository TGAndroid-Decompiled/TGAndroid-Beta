package defpackage;

import android.view.View;
import java.util.Locale;
public final class lyf implements yjf {
    public final byte a;
    public final wzf b;

    public lyf(wzf wzfVar, byte b) {
        this.a = b;
        this.b = wzfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                wzfVar.M0.setClickable(!bool.booleanValue());
                wzfVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    wzfVar.n0 = 1;
                    wzfVar.A0.setPosition(1);
                    wzfVar.A0.post(new hyf(wzfVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                wzfVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                pgf[] pgfVarArr = wzfVar.C0;
                pgf pgfVar = pgfVarArr[1];
                if (pgfVar != null) {
                    wzf.r1(pgfVar, true);
                    pgfVarArr[1].B0(0);
                    pgfVarArr[1].post(new hyf(wzfVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (wzfVar.L0 != floatValue) {
                    wzfVar.L0 = floatValue;
                    float v = vp1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = wzfVar.K0.getChildCount();
                        nve nveVar = wzfVar.K0;
                        if (i2 < childCount) {
                            View childAt = nveVar.getChildAt(i2);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            nveVar.setImportantForAccessibility(i);
                            wzfVar.K0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                wzfVar.P0((String) obj);
                return;
            default:
                s8d s8dVar = (s8d) obj;
                if (!wzfVar.isFinished) {
                    if (s8dVar == null) {
                        pm.h3(new hyf(wzfVar, (byte) 18));
                        return;
                    } else {
                        wzfVar.presentFragment(new e3g(s8dVar));
                        return;
                    }
                }
                return;
        }
    }
}

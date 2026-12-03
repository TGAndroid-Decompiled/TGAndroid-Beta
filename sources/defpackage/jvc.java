package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class jvc implements pic {
    public final byte a;
    public final xwc b;

    public jvc(xwc xwcVar, byte b) {
        this.a = b;
        this.b = xwcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                xwcVar.J0.setClickable(!bool.booleanValue());
                xwcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    xwcVar.k0 = 1;
                    xwcVar.x0.setPosition(1);
                    xwcVar.x0.post(new fvc(xwcVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                xwcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                pfc[] pfcVarArr = xwcVar.z0;
                pfc pfcVar = pfcVarArr[1];
                if (pfcVar != null) {
                    xwc.g1(pfcVar, true);
                    pfcVarArr[1].z0(0);
                    pfcVarArr[1].post(new fvc(xwcVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (xwcVar.I0 != floatValue) {
                    xwcVar.I0 = floatValue;
                    float x = cq1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = xwcVar.H0.getChildCount();
                        kub kubVar = xwcVar.H0;
                        if (i2 < childCount) {
                            View childAt = kubVar.getChildAt(i2);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            kubVar.setImportantForAccessibility(i);
                            xwcVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                xwcVar.H0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!xwcVar.isFinished) {
                    if (user == null) {
                        ol.d3(new fvc(xwcVar, (byte) 17));
                        return;
                    } else {
                        xwcVar.presentFragment(new j0d(user));
                        return;
                    }
                }
                return;
        }
    }
}

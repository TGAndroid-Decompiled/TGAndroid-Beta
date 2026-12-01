package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class puc implements vhc {
    public final byte a;
    public final dwc b;

    public puc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                dwcVar.J0.setClickable(!bool.booleanValue());
                dwcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    dwcVar.k0 = 1;
                    dwcVar.x0.setPosition(1);
                    dwcVar.x0.post(new luc(dwcVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                dwcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                vec[] vecVarArr = dwcVar.z0;
                vec vecVar = vecVarArr[1];
                if (vecVar != null) {
                    dwc.g1(vecVar, true);
                    vecVarArr[1].z0(0);
                    vecVarArr[1].post(new luc(dwcVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (dwcVar.I0 != floatValue) {
                    dwcVar.I0 = floatValue;
                    float x = pp1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = dwcVar.H0.getChildCount();
                        stb stbVar = dwcVar.H0;
                        if (i2 < childCount) {
                            View childAt = stbVar.getChildAt(i2);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            stbVar.setImportantForAccessibility(i);
                            dwcVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                dwcVar.H0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!dwcVar.isFinished) {
                    if (user == null) {
                        gl.d3(new luc(dwcVar, (byte) 17));
                        return;
                    } else {
                        dwcVar.presentFragment(new pzc(user));
                        return;
                    }
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class bwe implements qhe {
    public final byte a;
    public final pxe b;

    public bwe(pxe pxeVar, byte b) {
        this.a = b;
        this.b = pxeVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                pxeVar.M0.setClickable(!bool.booleanValue());
                pxeVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    pxeVar.n0 = 1;
                    pxeVar.A0.setPosition(1);
                    pxeVar.A0.post(new xve(pxeVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                pxeVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                cee[] ceeVarArr = pxeVar.C0;
                cee ceeVar = ceeVarArr[1];
                if (ceeVar != null) {
                    pxe.r1(ceeVar, true);
                    ceeVarArr[1].B0(0);
                    ceeVarArr[1].post(new xve(pxeVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (pxeVar.L0 != floatValue) {
                    pxeVar.L0 = floatValue;
                    float v = xr1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = pxeVar.K0.getChildCount();
                        csd csdVar = pxeVar.K0;
                        if (i2 < childCount) {
                            View childAt = csdVar.getChildAt(i2);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            csdVar.setImportantForAccessibility(i);
                            pxeVar.K0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                pxeVar.P0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!pxeVar.isFinished) {
                    if (user == null) {
                        an.h3(new xve(pxeVar, (byte) 18));
                        return;
                    } else {
                        pxeVar.presentFragment(new c1f(user));
                        return;
                    }
                }
                return;
        }
    }
}

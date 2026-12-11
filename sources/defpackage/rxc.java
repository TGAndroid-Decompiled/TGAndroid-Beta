package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class rxc implements xkc {
    public final byte a;
    public final hzc b;

    public rxc(hzc hzcVar, byte b) {
        this.a = b;
        this.b = hzcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                hzcVar.J0.setClickable(!bool.booleanValue());
                hzcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    hzcVar.k0 = 1;
                    hzcVar.x0.setPosition(1);
                    hzcVar.x0.post(new nxc(hzcVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                hzcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                whc[] whcVarArr = hzcVar.z0;
                whc whcVar = whcVarArr[1];
                if (whcVar != null) {
                    hzc.h1(whcVar, true);
                    whcVarArr[1].z0(0);
                    whcVarArr[1].post(new nxc(hzcVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (hzcVar.I0 != floatValue) {
                    hzcVar.I0 = floatValue;
                    float w = kq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = hzcVar.H0.getChildCount();
                        xwb xwbVar = hzcVar.H0;
                        if (i2 < childCount) {
                            View childAt = xwbVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            xwbVar.setImportantForAccessibility(i);
                            hzcVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                hzcVar.I0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!hzcVar.isFinished) {
                    if (user == null) {
                        am.f3(new nxc(hzcVar, (byte) 17));
                        return;
                    } else {
                        hzcVar.presentFragment(new p2d(user));
                        return;
                    }
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ayc implements glc {
    public final byte a;
    public final ozc b;

    public ayc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ozcVar.J0.setClickable(!bool.booleanValue());
                ozcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ozcVar.k0 = 1;
                    ozcVar.x0.setPosition(1);
                    ozcVar.x0.post(new wxc(ozcVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                ozcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                gic[] gicVarArr = ozcVar.z0;
                gic gicVar = gicVarArr[1];
                if (gicVar != null) {
                    ozc.g1(gicVar, true);
                    gicVarArr[1].z0(0);
                    gicVarArr[1].post(new wxc(ozcVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ozcVar.I0 != floatValue) {
                    ozcVar.I0 = floatValue;
                    float w = nq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = ozcVar.H0.getChildCount();
                        bxb bxbVar = ozcVar.H0;
                        if (i2 < childCount) {
                            View childAt = bxbVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            bxbVar.setImportantForAccessibility(i);
                            ozcVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                ozcVar.H0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ozcVar.isFinished) {
                    if (user == null) {
                        bm.f3(new wxc(ozcVar, (byte) 17));
                        return;
                    } else {
                        ozcVar.presentFragment(new a3d(user));
                        return;
                    }
                }
                return;
        }
    }
}

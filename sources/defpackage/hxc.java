package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class hxc implements mkc {
    public final byte a;
    public final wyc b;

    public hxc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                wycVar.J0.setClickable(!bool.booleanValue());
                wycVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    wycVar.k0 = 1;
                    wycVar.x0.setPosition(1);
                    wycVar.x0.post(new dxc(wycVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                wycVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                mhc[] mhcVarArr = wycVar.z0;
                mhc mhcVar = mhcVarArr[1];
                if (mhcVar != null) {
                    wyc.g1(mhcVar, true);
                    mhcVarArr[1].z0(0);
                    mhcVarArr[1].post(new dxc(wycVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (wycVar.I0 != floatValue) {
                    wycVar.I0 = floatValue;
                    float w = iq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = wycVar.H0.getChildCount();
                        gwb gwbVar = wycVar.H0;
                        if (i2 < childCount) {
                            View childAt = gwbVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            gwbVar.setImportantForAccessibility(i);
                            wycVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                wycVar.H0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!wycVar.isFinished) {
                    if (user == null) {
                        ul.e3(new dxc(wycVar, (byte) 17));
                        return;
                    } else {
                        wycVar.presentFragment(new e2d(user));
                        return;
                    }
                }
                return;
        }
    }
}

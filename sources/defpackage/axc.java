package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class axc implements fkc {
    public final byte a;
    public final pyc b;

    public axc(pyc pycVar, byte b) {
        this.a = b;
        this.b = pycVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                pycVar.J0.setClickable(!bool.booleanValue());
                pycVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    pycVar.k0 = 1;
                    pycVar.x0.setPosition(1);
                    pycVar.x0.post(new wwc(pycVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                pycVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                fhc[] fhcVarArr = pycVar.z0;
                fhc fhcVar = fhcVarArr[1];
                if (fhcVar != null) {
                    pyc.g1(fhcVar, true);
                    fhcVarArr[1].z0(0);
                    fhcVarArr[1].post(new wwc(pycVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (pycVar.I0 != floatValue) {
                    pycVar.I0 = floatValue;
                    float w = cq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = pycVar.H0.getChildCount();
                        zvb zvbVar = pycVar.H0;
                        if (i2 < childCount) {
                            View childAt = zvbVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            zvbVar.setImportantForAccessibility(i);
                            pycVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                pycVar.H0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!pycVar.isFinished) {
                    if (user == null) {
                        pl.e3(new wwc(pycVar, (byte) 17));
                        return;
                    } else {
                        pycVar.presentFragment(new x1d(user));
                        return;
                    }
                }
                return;
        }
    }
}

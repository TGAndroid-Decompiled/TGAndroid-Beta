package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class e3d implements cqc {
    public final byte a;
    public final s4d b;

    public e3d(s4d s4dVar, byte b) {
        this.a = b;
        this.b = s4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        s4d s4dVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                s4dVar.J0.setClickable(!bool.booleanValue());
                s4dVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    s4dVar.k0 = 1;
                    s4dVar.x0.setPosition(1);
                    s4dVar.x0.post(new a3d(s4dVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                s4dVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                pmc[] pmcVarArr = s4dVar.z0;
                pmc pmcVar = pmcVarArr[1];
                if (pmcVar != null) {
                    s4d.h1(pmcVar, true);
                    pmcVarArr[1].B0(0);
                    pmcVarArr[1].post(new a3d(s4dVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (s4dVar.I0 != floatValue) {
                    s4dVar.I0 = floatValue;
                    float w = xr1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = s4dVar.H0.getChildCount();
                        d1c d1cVar = s4dVar.H0;
                        if (i2 < childCount) {
                            View childAt = d1cVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            d1cVar.setImportantForAccessibility(i);
                            s4dVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                s4dVar.I0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!s4dVar.isFinished) {
                    if (user == null) {
                        bm.g3(new a3d(s4dVar, (byte) 17));
                        return;
                    } else {
                        s4dVar.presentFragment(new e8d(user));
                        return;
                    }
                }
                return;
        }
    }
}

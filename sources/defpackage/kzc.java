package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class kzc implements qmc {
    public final byte a;
    public final z0d b;

    public kzc(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                z0dVar.J0.setClickable(!bool.booleanValue());
                z0dVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    z0dVar.k0 = 1;
                    z0dVar.x0.setPosition(1);
                    z0dVar.x0.post(new gzc(z0dVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                z0dVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                pjc[] pjcVarArr = z0dVar.z0;
                pjc pjcVar = pjcVarArr[1];
                if (pjcVar != null) {
                    z0d.h1(pjcVar, true);
                    pjcVarArr[1].A0(0);
                    pjcVarArr[1].post(new gzc(z0dVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (z0dVar.I0 != floatValue) {
                    z0dVar.I0 = floatValue;
                    float w = ds1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = z0dVar.H0.getChildCount();
                        jyb jybVar = z0dVar.H0;
                        if (i2 < childCount) {
                            View childAt = jybVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            jybVar.setImportantForAccessibility(i);
                            z0dVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                z0dVar.I0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!z0dVar.isFinished) {
                    if (user == null) {
                        bm.f3(new gzc(z0dVar, (byte) 17));
                        return;
                    } else {
                        z0dVar.presentFragment(new j4d(user));
                        return;
                    }
                }
                return;
        }
    }
}

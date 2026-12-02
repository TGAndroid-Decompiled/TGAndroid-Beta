package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class kvc implements qic {
    public final byte a;
    public final ywc b;

    public kvc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ywcVar.J0.setClickable(!bool.booleanValue());
                ywcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ywcVar.k0 = 1;
                    ywcVar.x0.setPosition(1);
                    ywcVar.x0.post(new gvc(ywcVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                ywcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                qfc[] qfcVarArr = ywcVar.z0;
                qfc qfcVar = qfcVarArr[1];
                if (qfcVar != null) {
                    ywc.g1(qfcVar, true);
                    qfcVarArr[1].z0(0);
                    qfcVarArr[1].post(new gvc(ywcVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ywcVar.I0 != floatValue) {
                    ywcVar.I0 = floatValue;
                    float x = cq1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = ywcVar.H0.getChildCount();
                        lub lubVar = ywcVar.H0;
                        if (i2 < childCount) {
                            View childAt = lubVar.getChildAt(i2);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            lubVar.setImportantForAccessibility(i);
                            ywcVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                ywcVar.H0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ywcVar.isFinished) {
                    if (user == null) {
                        ol.d3(new gvc(ywcVar, (byte) 17));
                        return;
                    } else {
                        ywcVar.presentFragment(new k0d(user));
                        return;
                    }
                }
                return;
        }
    }
}

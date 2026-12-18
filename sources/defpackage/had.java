package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class had implements yvc {
    public final byte a;
    public final vbd b;

    public had(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                vbdVar.M0.setClickable(!bool.booleanValue());
                vbdVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    vbdVar.n0 = 1;
                    vbdVar.A0.setPosition(1);
                    vbdVar.A0.post(new dad(vbdVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                vbdVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                qsc[] qscVarArr = vbdVar.C0;
                qsc qscVar = qscVarArr[1];
                if (qscVar != null) {
                    vbd.o1(qscVar, true);
                    qscVarArr[1].B0(0);
                    qscVarArr[1].post(new dad(vbdVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (vbdVar.L0 != floatValue) {
                    vbdVar.L0 = floatValue;
                    float v = fr1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = vbdVar.K0.getChildCount();
                        y6c y6cVar = vbdVar.K0;
                        if (i2 < childCount) {
                            View childAt = y6cVar.getChildAt(i2);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            y6cVar.setImportantForAccessibility(i);
                            vbdVar.K0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                vbdVar.P0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!vbdVar.isFinished) {
                    if (user == null) {
                        cm.f3(new dad(vbdVar, (byte) 17));
                        return;
                    } else {
                        vbdVar.presentFragment(new ffd(user));
                        return;
                    }
                }
                return;
        }
    }
}

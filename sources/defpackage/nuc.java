package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class nuc implements shc {
    public final byte a;
    public final cwc b;

    public nuc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                cwcVar.J0.setClickable(!bool.booleanValue());
                cwcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    cwcVar.k0 = 1;
                    cwcVar.x0.setPosition(1);
                    cwcVar.x0.post(new juc(cwcVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                cwcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                tec[] tecVarArr = cwcVar.z0;
                tec tecVar = tecVarArr[1];
                if (tecVar != null) {
                    cwc.f1(tecVar, true);
                    tecVarArr[1].z0(0);
                    tecVarArr[1].post(new juc(cwcVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (cwcVar.I0 != floatValue) {
                    cwcVar.I0 = floatValue;
                    float x = pp1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = cwcVar.H0.getChildCount();
                        qtb qtbVar = cwcVar.H0;
                        if (i2 < childCount) {
                            View childAt = qtbVar.getChildAt(i2);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            qtbVar.setImportantForAccessibility(i);
                            cwcVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                cwcVar.G0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!cwcVar.isFinished) {
                    if (user == null) {
                        gl.d3(new juc(cwcVar, (byte) 17));
                        return;
                    } else {
                        cwcVar.presentFragment(new nzc(user));
                        return;
                    }
                }
                return;
        }
    }
}

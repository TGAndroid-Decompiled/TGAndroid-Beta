package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class kbd implements cxc {
    public final byte a;
    public final ycd b;

    public kbd(ycd ycdVar, byte b) {
        this.a = b;
        this.b = ycdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ycdVar.M0.setClickable(!bool.booleanValue());
                ycdVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ycdVar.n0 = 1;
                    ycdVar.A0.setPosition(1);
                    ycdVar.A0.post(new gbd(ycdVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                ycdVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                ptc[] ptcVarArr = ycdVar.C0;
                ptc ptcVar = ptcVarArr[1];
                if (ptcVar != null) {
                    ycd.r1(ptcVar, true);
                    ptcVarArr[1].B0(0);
                    ptcVarArr[1].post(new gbd(ycdVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ycdVar.L0 != floatValue) {
                    ycdVar.L0 = floatValue;
                    float v = bs1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = ycdVar.K0.getChildCount();
                        r7c r7cVar = ycdVar.K0;
                        if (i2 < childCount) {
                            View childAt = r7cVar.getChildAt(i2);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            r7cVar.setImportantForAccessibility(i);
                            ycdVar.K0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                ycdVar.P0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ycdVar.isFinished) {
                    if (user == null) {
                        cn.g3(new gbd(ycdVar, (byte) 18));
                        return;
                    } else {
                        ycdVar.presentFragment(new kgd(user));
                        return;
                    }
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class tzc implements xmc {
    public final byte a;
    public final i1d b;

    public tzc(i1d i1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                i1dVar.J0.setClickable(!bool.booleanValue());
                i1dVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    i1dVar.k0 = 1;
                    i1dVar.x0.setPosition(1);
                    i1dVar.x0.post(new pzc(i1dVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                i1dVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                wjc[] wjcVarArr = i1dVar.z0;
                wjc wjcVar = wjcVarArr[1];
                if (wjcVar != null) {
                    i1d.h1(wjcVar, true);
                    wjcVarArr[1].A0(0);
                    wjcVarArr[1].post(new pzc(i1dVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (i1dVar.I0 != floatValue) {
                    i1dVar.I0 = floatValue;
                    float w = ds1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = i1dVar.H0.getChildCount();
                        qyb qybVar = i1dVar.H0;
                        if (i2 < childCount) {
                            View childAt = qybVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            qybVar.setImportantForAccessibility(i);
                            i1dVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                i1dVar.I0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!i1dVar.isFinished) {
                    if (user == null) {
                        bm.f3(new pzc(i1dVar, (byte) 17));
                        return;
                    } else {
                        i1dVar.presentFragment(new t4d(user));
                        return;
                    }
                }
                return;
        }
    }
}

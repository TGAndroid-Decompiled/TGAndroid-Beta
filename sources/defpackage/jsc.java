package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class jsc implements rfc {
    public final byte a;
    public final ytc b;

    public jsc(ytc ytcVar, byte b) {
        this.a = b;
        this.b = ytcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ytcVar.E0.setClickable(!bool.booleanValue());
                ytcVar.F0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ytcVar.f0 = 1;
                    ytcVar.s0.setPosition(1);
                    ytcVar.s0.post(new gsc(ytcVar, (byte) 3));
                    return;
                }
                return;
            case 1:
                ytcVar.l0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                scc[] sccVarArr = ytcVar.u0;
                scc sccVar = sccVarArr[1];
                if (sccVar != null) {
                    ytc.c1(sccVar, true);
                    sccVarArr[1].x0(0);
                    sccVarArr[1].post(new gsc(ytcVar, (byte) 3));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ytcVar.D0 != floatValue) {
                    ytcVar.D0 = floatValue;
                    float x = bq1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = ytcVar.C0.getChildCount();
                        qrb qrbVar = ytcVar.C0;
                        if (i2 < childCount) {
                            View childAt = qrbVar.getChildAt(i2);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            qrbVar.setImportantForAccessibility(i);
                            ytcVar.C0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                ytcVar.F0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ytcVar.isFinished) {
                    if (user == null) {
                        hm.c3(new gsc(ytcVar, (byte) 9));
                        return;
                    } else {
                        ytcVar.presentFragment(new jxc(user));
                        return;
                    }
                }
                return;
        }
    }
}

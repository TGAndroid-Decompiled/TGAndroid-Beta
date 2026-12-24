package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ucd implements kyc {
    public final byte a;
    public final ied b;

    public ucd(ied iedVar, byte b) {
        this.a = b;
        this.b = iedVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                iedVar.M0.setClickable(!bool.booleanValue());
                iedVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    iedVar.n0 = 1;
                    iedVar.A0.setPosition(1);
                    iedVar.A0.post(new pcd(iedVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                iedVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                yuc[] yucVarArr = iedVar.C0;
                yuc yucVar = yucVarArr[1];
                if (yucVar != null) {
                    ied.o1(yucVar, true);
                    yucVarArr[1].B0(0);
                    yucVarArr[1].post(new pcd(iedVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (iedVar.L0 != floatValue) {
                    iedVar.L0 = floatValue;
                    float v = ds1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = iedVar.K0.getChildCount();
                        z8c z8cVar = iedVar.K0;
                        if (i2 < childCount) {
                            View childAt = z8cVar.getChildAt(i2);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            z8cVar.setImportantForAccessibility(i);
                            iedVar.K0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                iedVar.P0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!iedVar.isFinished) {
                    if (user == null) {
                        cn.g3(new pcd(iedVar, (byte) 17));
                        return;
                    } else {
                        iedVar.presentFragment(new thd(user));
                        return;
                    }
                }
                return;
        }
    }
}

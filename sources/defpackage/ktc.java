package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ktc implements ngc {
    public final byte a;
    public final zuc b;

    public ktc(zuc zucVar, byte b) {
        this.a = b;
        this.b = zucVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                zucVar.J0.setClickable(!bool.booleanValue());
                zucVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    zucVar.k0 = 1;
                    zucVar.x0.setPosition(1);
                    zucVar.x0.post(new gtc(zucVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                zucVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                odc[] odcVarArr = zucVar.z0;
                odc odcVar = odcVarArr[1];
                if (odcVar != null) {
                    zuc.f1(odcVar, true);
                    odcVarArr[1].y0(0);
                    odcVarArr[1].post(new gtc(zucVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (zucVar.I0 != floatValue) {
                    zucVar.I0 = floatValue;
                    float x = dp1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = zucVar.H0.getChildCount();
                        lsb lsbVar = zucVar.H0;
                        if (i2 < childCount) {
                            View childAt = lsbVar.getChildAt(i2);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            lsbVar.setImportantForAccessibility(i);
                            zucVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                zucVar.G0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!zucVar.isFinished) {
                    if (user == null) {
                        hl.d3(new gtc(zucVar, (byte) 17));
                        return;
                    } else {
                        zucVar.presentFragment(new kyc(user));
                        return;
                    }
                }
                return;
        }
    }
}

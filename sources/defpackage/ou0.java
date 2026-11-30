package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class ou0 implements hq7, iq7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ou0(lq7 lq7Var, hq7 hq7Var) {
        this.a = (byte) 2;
        this.b = new nca(lq7Var, this);
        this.c = new WeakReference(hq7Var);
    }

    @Override
    public final void a() {
        ((nca) this.b).a();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 310) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        lq7.e().n(this, 310);
                        rv0 rv0Var = (rv0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = rv0Var.a0;
                            if (activity != null) {
                                rv0Var.h0 = na1.i0(activity, 3, new al6(rv0Var, (byte) 10));
                                return;
                            }
                            return;
                        }
                        rv0Var.u((pv0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 278) {
                    ((id) obj).dismiss();
                    lq7.e().n(this, i);
                    hl.e3(new ub5(this, (byte) 17), 100L);
                    return;
                }
                return;
            default:
                hq7 hq7Var = (hq7) ((WeakReference) obj2).get();
                if (hq7Var != null) {
                    hq7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                ed4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public ou0(hq7 hq7Var, Object obj, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.b = obj;
    }
}

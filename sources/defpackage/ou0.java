package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class ou0 implements ap7, bp7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ou0(ep7 ep7Var, ap7 ap7Var) {
        this.a = (byte) 2;
        this.b = new hba(ep7Var, this);
        this.c = new WeakReference(ap7Var);
    }

    @Override
    public final void a() {
        ((hba) this.b).a();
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
                        ep7.e().n(this, 310);
                        rv0 rv0Var = (rv0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = rv0Var.a0;
                            if (activity != null) {
                                rv0Var.h0 = na1.h0(activity, 3, new wj6(rv0Var, (byte) 11));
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
                    ((hd) obj).dismiss();
                    ep7.e().n(this, i);
                    gl.e3(new ib5(this, (byte) 15), 100L);
                    return;
                }
                return;
            default:
                ap7 ap7Var = (ap7) ((WeakReference) obj2).get();
                if (ap7Var != null) {
                    ap7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                yc4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public ou0(ap7 ap7Var, Object obj, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.b = obj;
    }
}

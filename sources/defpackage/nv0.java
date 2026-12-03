package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class nv0 implements as7, bs7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nv0(es7 es7Var, as7 as7Var) {
        this.a = (byte) 2;
        this.b = new hea(es7Var, this);
        this.c = new WeakReference(as7Var);
    }

    @Override
    public final void a() {
        ((hea) this.b).a();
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
                        es7.e().n(this, 310);
                        pw0 pw0Var = (pw0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = pw0Var.a0;
                            if (activity != null) {
                                pw0Var.h0 = mb1.j0(activity, 3, new if9(pw0Var, (byte) 11));
                                return;
                            }
                            return;
                        }
                        pw0Var.u((nw0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 278) {
                    ((qd) obj).dismiss();
                    es7.e().n(this, i);
                    pl.f3(new sc5(this, (byte) 19), 100L);
                    return;
                }
                return;
            default:
                as7 as7Var = (as7) ((WeakReference) obj2).get();
                if (as7Var != null) {
                    as7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                ve4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public nv0(as7 as7Var, Object obj, byte b) {
        this.a = b;
        this.c = as7Var;
        this.b = obj;
    }
}

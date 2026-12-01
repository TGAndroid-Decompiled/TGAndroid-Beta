package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class av0 implements gr7, hr7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public av0(kr7 kr7Var, gr7 gr7Var) {
        this.a = (byte) 2;
        this.b = new oda(kr7Var, this);
        this.c = new WeakReference(gr7Var);
    }

    @Override
    public final void a() {
        ((oda) this.b).a();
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
                        kr7.e().n(this, 310);
                        cw0 cw0Var = (cw0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = cw0Var.a0;
                            if (activity != null) {
                                cw0Var.h0 = za1.i0(activity, 3, new xl6(cw0Var, (byte) 11));
                                return;
                            }
                            return;
                        }
                        cw0Var.u((aw0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 278) {
                    ((hd) obj).dismiss();
                    kr7.e().n(this, i);
                    gl.e3(new tb5(this, (byte) 20), 100L);
                    return;
                }
                return;
            default:
                gr7 gr7Var = (gr7) ((WeakReference) obj2).get();
                if (gr7Var != null) {
                    gr7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                zd4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public av0(gr7 gr7Var, Object obj, byte b) {
        this.a = b;
        this.c = gr7Var;
        this.b = obj;
    }
}

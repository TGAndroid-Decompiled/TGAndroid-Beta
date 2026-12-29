package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class fw0 implements ax7, bx7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public fw0(ex7 ex7Var, ax7 ax7Var) {
        this.a = (byte) 2;
        this.b = new zia(ex7Var, this);
        this.c = new WeakReference(ax7Var);
    }

    @Override
    public final void a() {
        ((zia) this.b).a();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dz0 dz0Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 316) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        ex7.e().n(this, 316);
                        hx0 hx0Var = (hx0) obj;
                        if (iArr[0] == 0) {
                            Activity activity = hx0Var.d0;
                            if (activity != null) {
                                hx0Var.k0 = cc1.r0(activity, 3, new sw9(hx0Var, (byte) 12));
                                return;
                            }
                            return;
                        }
                        hx0Var.u((fx0) obj2, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 284) {
                    ((ze) obj2).dismiss();
                    ex7.e().n(this, i);
                    nm.i3(new yy5(this, (byte) 1), 100L);
                    return;
                }
                return;
            case 2:
                ax7 ax7Var = (ax7) ((WeakReference) obj).get();
                if (ax7Var != null) {
                    ax7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                ug4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
            default:
                if (i == 230 && ((boolean[]) obj2)[0] && (dz0Var = ((dz0[]) obj)[0]) != null) {
                    dz0Var.dismiss();
                    return;
                }
                return;
        }
    }

    public fw0(ax7 ax7Var, Object obj, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.b = obj;
    }

    public fw0(boolean[] zArr, dz0[] dz0VarArr) {
        this.a = (byte) 3;
        this.b = zArr;
        this.c = dz0VarArr;
    }
}

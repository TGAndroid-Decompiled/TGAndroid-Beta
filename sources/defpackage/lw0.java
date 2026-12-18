package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class lw0 implements r18, s18 {
    public final byte a;
    public final Object b;
    public final Object c;

    public lw0(v18 v18Var, r18 r18Var) {
        this.a = (byte) 2;
        this.b = new zpa(v18Var, this);
        this.c = new WeakReference(r18Var);
    }

    @Override
    public final void a() {
        ((zpa) this.b).a();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 312) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        v18.e().n(this, 312);
                        nx0 nx0Var = (nx0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = nx0Var.d0;
                            if (activity != null) {
                                nx0Var.k0 = qc1.q0(activity, 3, new uu6(nx0Var));
                                return;
                            }
                            return;
                        }
                        nx0Var.u((kx0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 280) {
                    ((ee) obj).dismiss();
                    v18.e().n(this, i);
                    cm.g3(new ff5(this, (byte) 23), 100L);
                    return;
                }
                return;
            default:
                r18 r18Var = (r18) ((WeakReference) obj2).get();
                if (r18Var != null) {
                    r18Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                pj4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public lw0(r18 r18Var, Object obj, byte b) {
        this.a = b;
        this.c = r18Var;
        this.b = obj;
    }
}

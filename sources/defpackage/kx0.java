package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class kx0 implements f38, g38 {
    public final byte a;
    public final Object b;
    public final Object c;

    public kx0(j38 j38Var, f38 f38Var) {
        this.a = (byte) 2;
        this.b = new qra(j38Var, this);
        this.c = new WeakReference(f38Var);
    }

    @Override
    public final void a() {
        ((qra) this.b).a();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 316) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        j38.e().n(this, 316);
                        my0 my0Var = (my0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = my0Var.d0;
                            if (activity != null) {
                                my0Var.k0 = pd1.q0(activity, 3, new ew6(my0Var));
                                return;
                            }
                            return;
                        }
                        my0Var.u((jy0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 284) {
                    ((ef) obj).dismiss();
                    j38.e().n(this, i);
                    cn.h3(new rb5(this, (byte) 29), 100L);
                    return;
                }
                return;
            default:
                f38 f38Var = (f38) ((WeakReference) obj2).get();
                if (f38Var != null) {
                    f38Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                tk4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public kx0(f38 f38Var, Object obj, byte b) {
        this.a = b;
        this.c = f38Var;
        this.b = obj;
    }
}

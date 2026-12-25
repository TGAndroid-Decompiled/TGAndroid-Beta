package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class jx0 implements r28, s28 {
    public final byte a;
    public final Object b;
    public final Object c;

    public jx0(v28 v28Var, r28 r28Var) {
        this.a = (byte) 2;
        this.b = new qqa(v28Var, this);
        this.c = new WeakReference(r28Var);
    }

    @Override
    public final void a() {
        ((qqa) this.b).a();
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
                        v28.e().n(this, 316);
                        ly0 ly0Var = (ly0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = ly0Var.d0;
                            if (activity != null) {
                                ly0Var.k0 = nd1.q0(activity, 3, new bw6(ly0Var));
                                return;
                            }
                            return;
                        }
                        ly0Var.u((iy0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 284) {
                    ((ef) obj).dismiss();
                    v28.e().n(this, i);
                    cn.h3(new q46(this, (byte) 1), 100L);
                    return;
                }
                return;
            default:
                r28 r28Var = (r28) ((WeakReference) obj2).get();
                if (r28Var != null) {
                    r28Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                rk4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public jx0(r28 r28Var, Object obj, byte b) {
        this.a = b;
        this.c = r28Var;
        this.b = obj;
    }
}

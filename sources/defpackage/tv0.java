package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class tv0 implements tw7, uw7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public tv0(xw7 xw7Var, tw7 tw7Var) {
        this.a = (byte) 2;
        this.b = new xcd(xw7Var, this);
        this.c = new WeakReference(tw7Var);
    }

    @Override
    public final void a() {
        ((xcd) this.b).a();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 315) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        xw7.e().n(this, 315);
                        vw0 vw0Var = (vw0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = vw0Var.a0;
                            if (activity != null) {
                                vw0Var.h0 = wb1.j0(activity, 3, new cq6(vw0Var, (byte) 8));
                                return;
                            }
                            return;
                        }
                        vw0Var.u((sw0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 283) {
                    ((de) obj).dismiss();
                    xw7.e().n(this, i);
                    bm.h3(new ya5(this, (byte) 23), 100L);
                    return;
                }
                return;
            default:
                tw7 tw7Var = (tw7) ((WeakReference) obj2).get();
                if (tw7Var != null) {
                    tw7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                zf4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public tv0(tw7 tw7Var, Object obj, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.b = obj;
    }
}

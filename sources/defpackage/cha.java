package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class cha implements ServiceConnection {
    public final byte a;
    public Object b;

    public cha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        v37 v37Var;
        op5 op5Var = null;
        icg icgVar = null;
        switch (this.a) {
            case 0:
                int i = np5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof op5)) {
                        op5Var = (op5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        op5Var = obj;
                    }
                }
                v37 v37Var2 = new v37(op5Var, componentName, (byte) 20);
                if (((c21) ((WeakReference) this.b).get()) != null) {
                    e21.b = v37Var2;
                    if (gj7.w1(b6f.w0).Y2() && (v37Var = e21.b) != null) {
                        try {
                            ((mp5) ((op5) v37Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                r1g r1gVar = (r1g) this.b;
                r1gVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                r1gVar.a().post(new p1g(this, iBinder));
                return;
            default:
                djg.g("BillingClientTesting", "Billing Override Service connected.");
                rkg rkgVar = (rkg) this.b;
                int i2 = ubg.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof icg) {
                        icgVar = (icg) queryLocalInterface2;
                    } else {
                        icgVar = new o1g(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                rkgVar.E = icgVar;
                rkgVar.D = (byte) 2;
                int i3 = elg.a;
                gkh c = elg.c(26, emh.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                cj9 cj9Var = rkgVar.h;
                cj9Var.getClass();
                try {
                    cj9Var.F1(c, (mnh) cj9Var.b);
                    return;
                } catch (Throwable th) {
                    djg.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((c21) ((WeakReference) this.b).get()) != null) {
                    e21.b = null;
                    return;
                }
                return;
            case 1:
                r1g r1gVar = (r1g) this.b;
                r1gVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                r1gVar.a().post(new q1g(this, (byte) 0));
                return;
            default:
                djg.h("BillingClientTesting", "Billing Override Service disconnected.");
                rkg rkgVar = (rkg) this.b;
                rkgVar.E = null;
                rkgVar.D = (byte) 0;
                return;
        }
    }

    public cha() {
        this.a = (byte) 0;
    }
}

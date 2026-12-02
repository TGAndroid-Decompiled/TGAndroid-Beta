package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class gea implements ServiceConnection {
    public final byte a;
    public Object b;

    public gea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        aj2 aj2Var;
        wm5 wm5Var = null;
        lld lldVar = null;
        switch (this.a) {
            case 0:
                int i = vm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof wm5)) {
                        wm5Var = (wm5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        wm5Var = obj;
                    }
                }
                aj2 aj2Var2 = new aj2(wm5Var, componentName, (byte) 19);
                if (((i11) ((WeakReference) this.b).get()) != null) {
                    k11.b = aj2Var2;
                    if (zg7.s1(ygc.t0).T2() && (aj2Var = k11.b) != null) {
                        try {
                            ((um5) ((wm5) aj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                qad qadVar = (qad) this.b;
                qadVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                qadVar.a().post(new oad(this, iBinder));
                return;
            default:
                hsd.g("BillingClientTesting", "Billing Override Service connected.");
                vtd vtdVar = (vtd) this.b;
                int i2 = xkd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof lld) {
                        lldVar = (lld) queryLocalInterface2;
                    } else {
                        lldVar = new nad(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                vtdVar.E = lldVar;
                vtdVar.D = (byte) 2;
                int i3 = iud.a;
                nte c = iud.c(26, lve.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qib qibVar = vtdVar.h;
                qibVar.getClass();
                try {
                    qibVar.J(c, (twe) qibVar.b);
                    return;
                } catch (Throwable th) {
                    hsd.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((i11) ((WeakReference) this.b).get()) != null) {
                    k11.b = null;
                    return;
                }
                return;
            case 1:
                qad qadVar = (qad) this.b;
                qadVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                qadVar.a().post(new pad(this, (byte) 0));
                return;
            default:
                hsd.h("BillingClientTesting", "Billing Override Service disconnected.");
                vtd vtdVar = (vtd) this.b;
                vtdVar.E = null;
                vtdVar.D = (byte) 0;
                return;
        }
    }

    public gea() {
        this.a = (byte) 0;
    }
}

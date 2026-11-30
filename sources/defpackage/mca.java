package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class mca implements ServiceConnection {
    public final byte a;
    public Object b;

    public mca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vz6 vz6Var;
        el5 el5Var = null;
        hjd hjdVar = null;
        switch (this.a) {
            case 0:
                int i = dl5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof el5)) {
                        el5Var = (el5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        el5Var = obj;
                    }
                }
                vz6 vz6Var2 = new vz6(el5Var, componentName, false, (byte) 17);
                if (((l01) ((WeakReference) this.b).get()) != null) {
                    n01.b = vz6Var2;
                    if (ef7.s1(wec.t0).U2() && (vz6Var = n01.b) != null) {
                        try {
                            ((cl5) ((el5) vz6Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                n8d n8dVar = (n8d) this.b;
                n8dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                n8dVar.a().post(new l8d(this, iBinder));
                return;
            default:
                dqd.g("BillingClientTesting", "Billing Override Service connected.");
                rrd rrdVar = (rrd) this.b;
                int i2 = tid.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof hjd) {
                        hjdVar = (hjd) queryLocalInterface2;
                    } else {
                        hjdVar = new k8d(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                rrdVar.E = hjdVar;
                rrdVar.D = (byte) 2;
                int i3 = esd.a;
                lre c = esd.c(26, kte.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ylc ylcVar = rrdVar.h;
                ylcVar.getClass();
                try {
                    ylcVar.s(c, (sue) ylcVar.b);
                    return;
                } catch (Throwable th) {
                    dqd.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((l01) ((WeakReference) this.b).get()) != null) {
                    n01.b = null;
                    return;
                }
                return;
            case 1:
                n8d n8dVar = (n8d) this.b;
                n8dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                n8dVar.a().post(new m8d(this, (byte) 0));
                return;
            default:
                dqd.h("BillingClientTesting", "Billing Override Service disconnected.");
                rrd rrdVar = (rrd) this.b;
                rrdVar.E = null;
                rrdVar.D = (byte) 0;
                return;
        }
    }

    public mca() {
        this.a = (byte) 0;
    }
}

package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class fra implements ServiceConnection {
    public final byte a;
    public Object b;

    public fra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sl2 sl2Var;
        dv5 dv5Var = null;
        amf amfVar = null;
        switch (this.a) {
            case 0:
                int i = cv5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof dv5)) {
                        dv5Var = (dv5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        dv5Var = obj;
                    }
                }
                sl2 sl2Var2 = new sl2(dv5Var, componentName, false, (byte) 18);
                if (((e31) ((WeakReference) this.b).get()) != null) {
                    g31.b = sl2Var2;
                    if (kq7.w1(mfe.w0).Y2() && (sl2Var = g31.b) != null) {
                        try {
                            ((bv5) ((dv5) sl2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                hbf hbfVar = (hbf) this.b;
                hbfVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                hbfVar.a().post(new fbf(this, iBinder));
                return;
            default:
                vsf.g("BillingClientTesting", "Billing Override Service connected.");
                juf jufVar = (juf) this.b;
                int i2 = mlf.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof amf) {
                        amfVar = (amf) queryLocalInterface2;
                    } else {
                        amfVar = new ebf(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                jufVar.E = amfVar;
                jufVar.D = (byte) 2;
                int i3 = xuf.a;
                ztg c = xuf.c(26, xvg.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                l8b l8bVar = jufVar.h;
                l8bVar.getClass();
                try {
                    l8bVar.R(c, (fxg) l8bVar.b);
                    return;
                } catch (Throwable th) {
                    vsf.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((e31) ((WeakReference) this.b).get()) != null) {
                    g31.b = null;
                    return;
                }
                return;
            case 1:
                hbf hbfVar = (hbf) this.b;
                hbfVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                hbfVar.a().post(new gbf(this, (byte) 0));
                return;
            default:
                vsf.h("BillingClientTesting", "Billing Override Service disconnected.");
                juf jufVar = (juf) this.b;
                jufVar.E = null;
                jufVar.D = (byte) 0;
                return;
        }
    }

    public fra() {
        this.a = (byte) 0;
    }
}

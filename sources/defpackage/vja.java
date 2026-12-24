package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class vja implements ServiceConnection {
    public final byte a;
    public Object b;

    public vja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a57 a57Var;
        yp5 yp5Var = null;
        ftd ftdVar = null;
        switch (this.a) {
            case 0:
                int i = xp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof yp5)) {
                        yp5Var = (yp5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        yp5Var = obj;
                    }
                }
                a57 a57Var2 = new a57(yp5Var, componentName, false, (byte) 17);
                if (((q11) ((WeakReference) this.b).get()) != null) {
                    s11.b = a57Var2;
                    if (pk7.u1(znc.t0).V2() && (a57Var = s11.b) != null) {
                        try {
                            ((wp5) ((yp5) a57Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                lid lidVar = (lid) this.b;
                lidVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                lidVar.a().post(new jid(this, iBinder));
                return;
            default:
                d0e.g("BillingClientTesting", "Billing Override Service connected.");
                r1e r1eVar = (r1e) this.b;
                int i2 = rsd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof ftd) {
                        ftdVar = (ftd) queryLocalInterface2;
                    } else {
                        ftdVar = new iid(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                r1eVar.E = ftdVar;
                r1eVar.D = (byte) 2;
                int i3 = e2e.a;
                h1f c = e2e.c(26, f3f.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                zob zobVar = r1eVar.h;
                zobVar.getClass();
                try {
                    zobVar.L(c, (n4f) zobVar.b);
                    return;
                } catch (Throwable th) {
                    d0e.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((q11) ((WeakReference) this.b).get()) != null) {
                    s11.b = null;
                    return;
                }
                return;
            case 1:
                lid lidVar = (lid) this.b;
                lidVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                lidVar.a().post(new kid(this, (byte) 0));
                return;
            default:
                d0e.h("BillingClientTesting", "Billing Override Service disconnected.");
                r1e r1eVar = (r1e) this.b;
                r1eVar.E = null;
                r1eVar.D = (byte) 0;
                return;
        }
    }

    public vja() {
        this.a = (byte) 0;
    }
}

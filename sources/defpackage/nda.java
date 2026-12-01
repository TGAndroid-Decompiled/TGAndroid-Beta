package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class nda implements ServiceConnection {
    public final byte a;
    public Object b;

    public nda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ni2 ni2Var;
        bm5 bm5Var = null;
        hkd hkdVar = null;
        switch (this.a) {
            case 0:
                int i = am5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof bm5)) {
                        bm5Var = (bm5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        bm5Var = obj;
                    }
                }
                ni2 ni2Var2 = new ni2(bm5Var, componentName, (byte) 19);
                if (((w01) ((WeakReference) this.b).get()) != null) {
                    y01.b = ni2Var2;
                    if (fg7.s1(yfc.t0).U2() && (ni2Var = y01.b) != null) {
                        try {
                            ((zl5) ((bm5) ni2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                n9d n9dVar = (n9d) this.b;
                n9dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                n9dVar.a().post(new l9d(this, iBinder));
                return;
            default:
                drd.g("BillingClientTesting", "Billing Override Service connected.");
                ssd ssdVar = (ssd) this.b;
                int i2 = tjd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof hkd) {
                        hkdVar = (hkd) queryLocalInterface2;
                    } else {
                        hkdVar = new k9d(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                ssdVar.E = hkdVar;
                ssdVar.D = (byte) 2;
                int i3 = ftd.a;
                kse c = ftd.c(26, jue.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                mob mobVar = ssdVar.h;
                mobVar.getClass();
                try {
                    mobVar.V(c, (rve) mobVar.b);
                    return;
                } catch (Throwable th) {
                    drd.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((w01) ((WeakReference) this.b).get()) != null) {
                    y01.b = null;
                    return;
                }
                return;
            case 1:
                n9d n9dVar = (n9d) this.b;
                n9dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                n9dVar.a().post(new m9d(this, (byte) 0));
                return;
            default:
                drd.h("BillingClientTesting", "Billing Override Service disconnected.");
                ssd ssdVar = (ssd) this.b;
                ssdVar.E = null;
                ssdVar.D = (byte) 0;
                return;
        }
    }

    public nda() {
        this.a = (byte) 0;
    }
}

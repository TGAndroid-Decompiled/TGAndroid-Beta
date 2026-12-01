package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class rda implements ServiceConnection {
    public final byte a;
    public Object b;

    public rda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ni2 ni2Var;
        bm5 bm5Var = null;
        lkd lkdVar = null;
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
                    if (fg7.s1(dgc.t0).U2() && (ni2Var = y01.b) != null) {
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
                r9d r9dVar = (r9d) this.b;
                r9dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                r9dVar.a().post(new p9d(this, iBinder));
                return;
            default:
                hrd.g("BillingClientTesting", "Billing Override Service connected.");
                wsd wsdVar = (wsd) this.b;
                int i2 = xjd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof lkd) {
                        lkdVar = (lkd) queryLocalInterface2;
                    } else {
                        lkdVar = new o9d(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                wsdVar.E = lkdVar;
                wsdVar.D = (byte) 2;
                int i3 = jtd.a;
                ose c = jtd.c(26, nue.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qob qobVar = wsdVar.h;
                qobVar.getClass();
                try {
                    qobVar.V(c, (vve) qobVar.b);
                    return;
                } catch (Throwable th) {
                    hrd.i("BillingLogger", "Unable to log.", th);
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
                r9d r9dVar = (r9d) this.b;
                r9dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                r9dVar.a().post(new q9d(this, (byte) 0));
                return;
            default:
                hrd.h("BillingClientTesting", "Billing Override Service disconnected.");
                wsd wsdVar = (wsd) this.b;
                wsdVar.E = null;
                wsdVar.D = (byte) 0;
                return;
        }
    }

    public rda() {
        this.a = (byte) 0;
    }
}

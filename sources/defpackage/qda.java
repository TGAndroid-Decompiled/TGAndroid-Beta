package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class qda implements ServiceConnection {
    public final byte a;
    public Object b;

    public qda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ni2 ni2Var;
        cm5 cm5Var = null;
        kkd kkdVar = null;
        switch (this.a) {
            case 0:
                int i = bm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof cm5)) {
                        cm5Var = (cm5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        cm5Var = obj;
                    }
                }
                ni2 ni2Var2 = new ni2(cm5Var, componentName, (byte) 19);
                if (((w01) ((WeakReference) this.b).get()) != null) {
                    y01.b = ni2Var2;
                    if (fg7.s1(bgc.t0).U2() && (ni2Var = y01.b) != null) {
                        try {
                            ((am5) ((cm5) ni2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ae4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                q9d q9dVar = (q9d) this.b;
                q9dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                q9dVar.a().post(new o9d(this, iBinder));
                return;
            default:
                grd.g("BillingClientTesting", "Billing Override Service connected.");
                vsd vsdVar = (vsd) this.b;
                int i2 = wjd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof kkd) {
                        kkdVar = (kkd) queryLocalInterface2;
                    } else {
                        kkdVar = new n9d(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                vsdVar.E = kkdVar;
                vsdVar.D = (byte) 2;
                int i3 = itd.a;
                nse c = itd.c(26, mue.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                pob pobVar = vsdVar.h;
                pobVar.getClass();
                try {
                    pobVar.V(c, (uve) pobVar.b);
                    return;
                } catch (Throwable th) {
                    grd.i("BillingLogger", "Unable to log.", th);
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
                q9d q9dVar = (q9d) this.b;
                q9dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                q9dVar.a().post(new p9d(this, (byte) 0));
                return;
            default:
                grd.h("BillingClientTesting", "Billing Override Service disconnected.");
                vsd vsdVar = (vsd) this.b;
                vsdVar.E = null;
                vsdVar.D = (byte) 0;
                return;
        }
    }

    public qda() {
        this.a = (byte) 0;
    }
}

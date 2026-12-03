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
        bj2 bj2Var;
        xm5 xm5Var = null;
        kld kldVar = null;
        switch (this.a) {
            case 0:
                int i = wm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof xm5)) {
                        xm5Var = (xm5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        xm5Var = obj;
                    }
                }
                bj2 bj2Var2 = new bj2(xm5Var, componentName, (byte) 19);
                if (((j11) ((WeakReference) this.b).get()) != null) {
                    l11.b = bj2Var2;
                    if (ah7.s1(ygc.t0).U2() && (bj2Var = l11.b) != null) {
                        try {
                            ((vm5) ((xm5) bj2Var.b)).b();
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
                pad padVar = (pad) this.b;
                padVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                padVar.a().post(new nad(this, iBinder));
                return;
            default:
                gsd.g("BillingClientTesting", "Billing Override Service connected.");
                utd utdVar = (utd) this.b;
                int i2 = wkd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof kld) {
                        kldVar = (kld) queryLocalInterface2;
                    } else {
                        kldVar = new mad(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                utdVar.E = kldVar;
                utdVar.D = (byte) 2;
                int i3 = hud.a;
                mte c = hud.c(26, kve.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qib qibVar = utdVar.h;
                qibVar.getClass();
                try {
                    qibVar.J(c, (swe) qibVar.b);
                    return;
                } catch (Throwable th) {
                    gsd.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((j11) ((WeakReference) this.b).get()) != null) {
                    l11.b = null;
                    return;
                }
                return;
            case 1:
                pad padVar = (pad) this.b;
                padVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                padVar.a().post(new oad(this, (byte) 0));
                return;
            default:
                gsd.h("BillingClientTesting", "Billing Override Service disconnected.");
                utd utdVar = (utd) this.b;
                utdVar.E = null;
                utdVar.D = (byte) 0;
                return;
        }
    }

    public gea() {
        this.a = (byte) 0;
    }
}

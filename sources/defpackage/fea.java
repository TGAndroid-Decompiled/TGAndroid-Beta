package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class fea implements ServiceConnection {
    public final byte a;
    public Object b;

    public fea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        aj2 aj2Var;
        vm5 vm5Var = null;
        kld kldVar = null;
        switch (this.a) {
            case 0:
                int i = um5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof vm5)) {
                        vm5Var = (vm5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        vm5Var = obj;
                    }
                }
                aj2 aj2Var2 = new aj2(vm5Var, componentName, (byte) 19);
                if (((i11) ((WeakReference) this.b).get()) != null) {
                    k11.b = aj2Var2;
                    if (yg7.s1(xgc.t0).T2() && (aj2Var = k11.b) != null) {
                        try {
                            ((tm5) ((vm5) aj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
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
                pib pibVar = utdVar.h;
                pibVar.getClass();
                try {
                    pibVar.J(c, (swe) pibVar.b);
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
                if (((i11) ((WeakReference) this.b).get()) != null) {
                    k11.b = null;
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

    public fea() {
        this.a = (byte) 0;
    }
}

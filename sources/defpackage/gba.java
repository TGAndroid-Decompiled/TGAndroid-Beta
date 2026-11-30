package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class gba implements ServiceConnection {
    public final byte a;
    public Object b;

    public gba(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uy6 uy6Var;
        ak5 ak5Var = null;
        phd phdVar = null;
        switch (this.a) {
            case 0:
                int i = zj5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof ak5)) {
                        ak5Var = (ak5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        ak5Var = obj;
                    }
                }
                uy6 uy6Var2 = new uy6(ak5Var, componentName, false, (byte) 17);
                if (((l01) ((WeakReference) this.b).get()) != null) {
                    n01.b = uy6Var2;
                    if (ce7.s1(pdc.t0).U2() && (uy6Var = n01.b) != null) {
                        try {
                            ((yj5) ((ak5) uy6Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                v6d v6dVar = (v6d) this.b;
                v6dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                v6dVar.a().post(new t6d(this, iBinder));
                return;
            default:
                lod.g("BillingClientTesting", "Billing Override Service connected.");
                zpd zpdVar = (zpd) this.b;
                int i2 = bhd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof phd) {
                        phdVar = (phd) queryLocalInterface2;
                    } else {
                        phdVar = new s6d(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                zpdVar.E = phdVar;
                zpdVar.D = (byte) 2;
                int i3 = mqd.a;
                tpe c = mqd.c(26, rre.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qkc qkcVar = zpdVar.h;
                qkcVar.getClass();
                try {
                    qkcVar.r(c, (zse) qkcVar.b);
                    return;
                } catch (Throwable th) {
                    lod.i("BillingLogger", "Unable to log.", th);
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
                v6d v6dVar = (v6d) this.b;
                v6dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                v6dVar.a().post(new u6d(this, (byte) 0));
                return;
            default:
                lod.h("BillingClientTesting", "Billing Override Service disconnected.");
                zpd zpdVar = (zpd) this.b;
                zpdVar.E = null;
                zpdVar.D = (byte) 0;
                return;
        }
    }

    public gba() {
        this.a = (byte) 0;
    }
}

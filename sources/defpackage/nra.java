package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class nra implements ServiceConnection {
    public final byte a;
    public Object b;

    public nra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bm2 bm2Var;
        mv5 mv5Var = null;
        t2e t2eVar = null;
        switch (this.a) {
            case 0:
                int i = lv5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof mv5)) {
                        mv5Var = (mv5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        mv5Var = obj;
                    }
                }
                bm2 bm2Var2 = new bm2(mv5Var, componentName, false, (byte) 18);
                if (((k31) ((WeakReference) this.b).get()) != null) {
                    m31.b = bm2Var2;
                    if (pq7.v1(hwc.w0).X2() && (bm2Var = m31.b) != null) {
                        try {
                            ((kv5) ((mv5) bm2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                bsd bsdVar = (bsd) this.b;
                bsdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                bsdVar.a().post(new zrd(this, iBinder));
                return;
            default:
                o9e.g("BillingClientTesting", "Billing Override Service connected.");
                cbe cbeVar = (cbe) this.b;
                int i2 = f2e.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof t2e) {
                        t2eVar = (t2e) queryLocalInterface2;
                    } else {
                        t2eVar = new yrd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                cbeVar.E = t2eVar;
                cbeVar.D = (byte) 2;
                int i3 = pbe.a;
                taf c = pbe.c(26, rcf.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                s8b s8bVar = cbeVar.h;
                s8bVar.getClass();
                try {
                    s8bVar.R(c, (zdf) s8bVar.b);
                    return;
                } catch (Throwable th) {
                    o9e.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((k31) ((WeakReference) this.b).get()) != null) {
                    m31.b = null;
                    return;
                }
                return;
            case 1:
                bsd bsdVar = (bsd) this.b;
                bsdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                bsdVar.a().post(new asd(this, (byte) 0));
                return;
            default:
                o9e.h("BillingClientTesting", "Billing Override Service disconnected.");
                cbe cbeVar = (cbe) this.b;
                cbeVar.E = null;
                cbeVar.D = (byte) 0;
                return;
        }
    }

    public nra() {
        this.a = (byte) 0;
    }
}

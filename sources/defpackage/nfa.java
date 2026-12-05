package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class nfa implements ServiceConnection {
    public final byte a;
    public Object b;

    public nfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        aj2 aj2Var;
        en5 en5Var = null;
        and andVar = null;
        switch (this.a) {
            case 0:
                int i = dn5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof en5)) {
                        en5Var = (en5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        en5Var = obj;
                    }
                }
                aj2 aj2Var2 = new aj2(en5Var, componentName, (byte) 19);
                if (((j11) ((WeakReference) this.b).get()) != null) {
                    l11.b = aj2Var2;
                    if (kh7.s1(nic.t0).U2() && (aj2Var = l11.b) != null) {
                        try {
                            ((cn5) ((en5) aj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ecd ecdVar = (ecd) this.b;
                ecdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                ecdVar.a().post(new ccd(this, iBinder));
                return;
            default:
                wtd.g("BillingClientTesting", "Billing Override Service connected.");
                kvd kvdVar = (kvd) this.b;
                int i2 = mmd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof and) {
                        andVar = (and) queryLocalInterface2;
                    } else {
                        andVar = new bcd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                kvdVar.E = andVar;
                kvdVar.D = (byte) 2;
                int i3 = xvd.a;
                cve c = xvd.c(26, bxe.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                dkb dkbVar = kvdVar.h;
                dkbVar.getClass();
                try {
                    dkbVar.M(c, (jye) dkbVar.b);
                    return;
                } catch (Throwable th) {
                    wtd.i("BillingLogger", "Unable to log.", th);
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
                ecd ecdVar = (ecd) this.b;
                ecdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                ecdVar.a().post(new dcd(this, (byte) 0));
                return;
            default:
                wtd.h("BillingClientTesting", "Billing Override Service disconnected.");
                kvd kvdVar = (kvd) this.b;
                kvdVar.E = null;
                kvdVar.D = (byte) 0;
                return;
        }
    }

    public nfa() {
        this.a = (byte) 0;
    }
}

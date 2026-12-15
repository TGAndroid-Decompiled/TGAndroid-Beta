package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class tha implements ServiceConnection {
    public final byte a;
    public Object b;

    public tha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        ip5 ip5Var = null;
        jpd jpdVar = null;
        switch (this.a) {
            case 0:
                int i = hp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof ip5)) {
                        ip5Var = (ip5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        ip5Var = obj;
                    }
                }
                vj2 vj2Var2 = new vj2(ip5Var, componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (ij7.s1(wkc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((gp5) ((ip5) vj2Var.b)).b();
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
                oed oedVar = (oed) this.b;
                oedVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                oedVar.a().post(new med(this, iBinder));
                return;
            default:
                ewd.g("BillingClientTesting", "Billing Override Service connected.");
                txd txdVar = (txd) this.b;
                int i2 = vod.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof jpd) {
                        jpdVar = (jpd) queryLocalInterface2;
                    } else {
                        jpdVar = new led(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                txdVar.E = jpdVar;
                txdVar.D = (byte) 2;
                int i3 = gyd.a;
                lxe c = gyd.c(26, jze.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                bza bzaVar = txdVar.h;
                bzaVar.getClass();
                try {
                    bzaVar.S(c, (r0f) bzaVar.b);
                    return;
                } catch (Throwable th) {
                    ewd.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = null;
                    return;
                }
                return;
            case 1:
                oed oedVar = (oed) this.b;
                oedVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                oedVar.a().post(new ned(this, (byte) 0));
                return;
            default:
                ewd.h("BillingClientTesting", "Billing Override Service disconnected.");
                txd txdVar = (txd) this.b;
                txdVar.E = null;
                txdVar.D = (byte) 0;
                return;
        }
    }

    public tha() {
        this.a = (byte) 0;
    }
}

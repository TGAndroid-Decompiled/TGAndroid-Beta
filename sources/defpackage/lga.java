package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class lga implements ServiceConnection {
    public final byte a;
    public Object b;

    public lga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jj2 jj2Var;
        no5 no5Var = null;
        rnd rndVar = null;
        switch (this.a) {
            case 0:
                int i = mo5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof no5)) {
                        no5Var = (no5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        no5Var = obj;
                    }
                }
                jj2 jj2Var2 = new jj2(no5Var, componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = jj2Var2;
                    if (li7.s1(djc.t0).U2() && (jj2Var = v11.b) != null) {
                        try {
                            ((lo5) ((no5) jj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                wcd wcdVar = (wcd) this.b;
                wcdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                wcdVar.a().post(new ucd(this, iBinder));
                return;
            default:
                nud.g("BillingClientTesting", "Billing Override Service connected.");
                bwd bwdVar = (bwd) this.b;
                int i2 = dnd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof rnd) {
                        rndVar = (rnd) queryLocalInterface2;
                    } else {
                        rndVar = new tcd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                bwdVar.E = rndVar;
                bwdVar.D = (byte) 2;
                int i3 = owd.a;
                sve c = owd.c(26, qxe.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qec qecVar = bwdVar.h;
                qecVar.getClass();
                try {
                    qecVar.K(c, (yye) qecVar.b);
                    return;
                } catch (Throwable th) {
                    nud.i("BillingLogger", "Unable to log.", th);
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
                wcd wcdVar = (wcd) this.b;
                wcdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                wcdVar.a().post(new vcd(this, (byte) 0));
                return;
            default:
                nud.h("BillingClientTesting", "Billing Override Service disconnected.");
                bwd bwdVar = (bwd) this.b;
                bwdVar.E = null;
                bwdVar.D = (byte) 0;
                return;
        }
    }

    public lga() {
        this.a = (byte) 0;
    }
}

package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class tga implements ServiceConnection {
    public final byte a;
    public Object b;

    public tga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jj2 jj2Var;
        oo5 oo5Var = null;
        ynd yndVar = null;
        switch (this.a) {
            case 0:
                int i = no5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof oo5)) {
                        oo5Var = (oo5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        oo5Var = obj;
                    }
                }
                jj2 jj2Var2 = new jj2(oo5Var, componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = jj2Var2;
                    if (xi7.s1(njc.t0).U2() && (jj2Var = v11.b) != null) {
                        try {
                            ((mo5) ((oo5) jj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ddd dddVar = (ddd) this.b;
                dddVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                dddVar.a().post(new bdd(this, iBinder));
                return;
            default:
                tud.g("BillingClientTesting", "Billing Override Service connected.");
                iwd iwdVar = (iwd) this.b;
                int i2 = knd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof ynd) {
                        yndVar = (ynd) queryLocalInterface2;
                    } else {
                        yndVar = new add(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                iwdVar.E = yndVar;
                iwdVar.D = (byte) 2;
                int i3 = vwd.a;
                awe c = vwd.c(26, yxe.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                vec vecVar = iwdVar.h;
                vecVar.getClass();
                try {
                    vecVar.I(c, (hze) vecVar.b);
                    return;
                } catch (Throwable th) {
                    tud.i("BillingLogger", "Unable to log.", th);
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
                ddd dddVar = (ddd) this.b;
                dddVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                dddVar.a().post(new cdd(this, (byte) 0));
                return;
            default:
                tud.h("BillingClientTesting", "Billing Override Service disconnected.");
                iwd iwdVar = (iwd) this.b;
                iwdVar.E = null;
                iwdVar.D = (byte) 0;
                return;
        }
    }

    public tga() {
        this.a = (byte) 0;
    }
}

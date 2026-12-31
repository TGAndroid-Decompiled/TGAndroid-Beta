package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class pca implements ServiceConnection {
    public final byte a;
    public Object b;

    public pca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uh2 uh2Var;
        km5 km5Var = null;
        rng rngVar = null;
        switch (this.a) {
            case 0:
                int i = jm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof km5)) {
                        km5Var = (km5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        km5Var = obj;
                    }
                }
                uh2 uh2Var2 = new uh2(km5Var, componentName, false, (byte) 23);
                if (((s11) ((WeakReference) this.b).get()) != null) {
                    j4h.b = uh2Var2;
                    if (gg7.w1(zhf.w0).W2() && (uh2Var = j4h.b) != null) {
                        try {
                            ((im5) ((km5) uh2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                bdg bdgVar = (bdg) this.b;
                bdgVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                bdgVar.a().post(new zcg(this, iBinder));
                return;
            default:
                mug.g("BillingClientTesting", "Billing Override Service connected.");
                awg awgVar = (awg) this.b;
                int i2 = dng.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof rng) {
                        rngVar = (rng) queryLocalInterface2;
                    } else {
                        rngVar = new ycg(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                awgVar.E = rngVar;
                awgVar.D = (byte) 2;
                int i3 = nwg.a;
                ovh c = nwg.c(26, mxh.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                rpg rpgVar = awgVar.h;
                rpgVar.getClass();
                try {
                    rpgVar.j(c, (uyh) rpgVar.b);
                    return;
                } catch (Throwable th) {
                    mug.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((s11) ((WeakReference) this.b).get()) != null) {
                    j4h.b = null;
                    return;
                }
                return;
            case 1:
                bdg bdgVar = (bdg) this.b;
                bdgVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                bdgVar.a().post(new adg(this, (byte) 0));
                return;
            default:
                mug.h("BillingClientTesting", "Billing Override Service disconnected.");
                awg awgVar = (awg) this.b;
                awgVar.E = null;
                awgVar.D = (byte) 0;
                return;
        }
    }

    public pca() {
        this.a = (byte) 0;
    }
}

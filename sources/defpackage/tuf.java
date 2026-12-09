package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
public final class tuf extends h55 {
    public static final ek6 X = new ek6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public us F;
    public final CastDevice G;
    public final qvf H;
    public final HashMap I;
    public final Bundle J;
    public cuf K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public aod Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public tuf(Context context, Looper looper, rg4 rg4Var, CastDevice castDevice, qvf qvfVar, Bundle bundle, n55 n55Var, o55 o55Var) {
        super(10, rg4Var, n55Var, o55Var, context, looper);
        this.G = castDevice;
        this.H = qvfVar;
        this.J = bundle;
        this.I = new HashMap();
        new AtomicLong(0L);
        this.W = new HashMap();
        this.R = -1;
        this.S = -1;
        this.F = null;
        this.L = null;
        this.P = 0.0d;
        E();
        this.M = false;
        this.Q = null;
        E();
    }

    public final void B() {
        X.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.I) {
            this.I.clear();
        }
    }

    public final void C(int i, long j) {
        th0 th0Var;
        synchronized (this.W) {
            th0Var = (th0) this.W.remove(Long.valueOf(j));
        }
        if (th0Var != null) {
            th0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        o5f.i(castDevice, "device should not be null");
        if (!castDevice.c(2048) && castDevice.c(4) && !castDevice.c(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        if (queryLocalInterface instanceof vkd) {
            return (vkd) queryLocalInterface;
        }
        return new vkd(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        ek6 ek6Var = X;
        ek6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        cuf cufVar = this.K;
        tuf tufVar = null;
        this.K = null;
        if (cufVar != null) {
            tuf tufVar2 = (tuf) cufVar.c.getAndSet(null);
            if (tufVar2 != null) {
                tufVar2.R = -1;
                tufVar2.S = -1;
                tufVar2.F = null;
                tufVar2.L = null;
                tufVar2.P = 0.0d;
                tufVar2.E();
                tufVar2.M = false;
                tufVar2.Q = null;
                tufVar = tufVar2;
            }
            if (tufVar != null) {
                B();
                try {
                    try {
                        ((vkd) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    ek6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        ek6Var.b("already disposed, so short-circuiting", new Object[0]);
    }

    @Override
    public final Bundle g() {
        Bundle bundle = this.V;
        if (bundle == null) {
            return null;
        }
        this.V = null;
        return bundle;
    }

    @Override
    public final Bundle h() {
        Bundle bundle = new Bundle();
        X.b("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.T, this.U);
        CastDevice castDevice = this.G;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", 0L);
        Bundle bundle2 = this.J;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        cuf cufVar = new cuf(this);
        this.K = cufVar;
        bundle.putParcelable("listener", new BinderWrapper(cufVar));
        String str = this.T;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.U;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }

    @Override
    public final int i() {
        return 12800000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override
    public final void s(bv2 bv2Var) {
        super.s(bv2Var);
        B();
    }

    @Override
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        X.b("in onPostInitHandler; statusCode=%d", Integer.valueOf(i));
        if (i == 0 || i == 2300) {
            this.N = true;
            this.O = true;
        }
        if (i == 2300) {
            Bundle bundle2 = new Bundle();
            this.V = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }
}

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
public final class k9g extends yb5 {
    public static final sr6 X = new sr6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public xt F;
    public final CastDevice G;
    public final gag H;
    public final HashMap I;
    public final Bundle J;
    public t8g K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public v2e Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public k9g(Context context, Looper looper, am4 am4Var, CastDevice castDevice, gag gagVar, Bundle bundle, ec5 ec5Var, fc5 fc5Var) {
        super(10, am4Var, ec5Var, fc5Var, context, looper);
        this.G = castDevice;
        this.H = gagVar;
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
        gj0 gj0Var;
        synchronized (this.W) {
            gj0Var = (gj0) this.W.remove(Long.valueOf(j));
        }
        if (gj0Var != null) {
            gj0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        zkf.i(castDevice, "device should not be null");
        if (!castDevice.d(2048) && castDevice.d(4) && !castDevice.d(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        if (queryLocalInterface instanceof szd) {
            return (szd) queryLocalInterface;
        }
        return new szd(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        sr6 sr6Var = X;
        sr6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        t8g t8gVar = this.K;
        k9g k9gVar = null;
        this.K = null;
        if (t8gVar != null) {
            k9g k9gVar2 = (k9g) t8gVar.c.getAndSet(null);
            if (k9gVar2 != null) {
                k9gVar2.R = -1;
                k9gVar2.S = -1;
                k9gVar2.F = null;
                k9gVar2.L = null;
                k9gVar2.P = 0.0d;
                k9gVar2.E();
                k9gVar2.M = false;
                k9gVar2.Q = null;
                k9gVar = k9gVar2;
            }
            if (k9gVar != null) {
                B();
                try {
                    try {
                        ((szd) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    sr6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        sr6Var.b("already disposed, so short-circuiting", new Object[0]);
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
        t8g t8gVar = new t8g(this);
        this.K = t8gVar;
        bundle.putParcelable("listener", new BinderWrapper(t8gVar));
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
    public final void s(vx2 vx2Var) {
        super.s(vx2Var);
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

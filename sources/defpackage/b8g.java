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
public final class b8g extends vb5 {
    public static final pr6 X = new pr6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public xt F;
    public final CastDevice G;
    public final x8g H;
    public final HashMap I;
    public final Bundle J;
    public k7g K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public m1e Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public b8g(Context context, Looper looper, yl4 yl4Var, CastDevice castDevice, x8g x8gVar, Bundle bundle, bc5 bc5Var, cc5 cc5Var) {
        super(10, yl4Var, bc5Var, cc5Var, context, looper);
        this.G = castDevice;
        this.H = x8gVar;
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
        rjf.i(castDevice, "device should not be null");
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
        if (queryLocalInterface instanceof jyd) {
            return (jyd) queryLocalInterface;
        }
        return new jyd(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        pr6 pr6Var = X;
        pr6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        k7g k7gVar = this.K;
        b8g b8gVar = null;
        this.K = null;
        if (k7gVar != null) {
            b8g b8gVar2 = (b8g) k7gVar.c.getAndSet(null);
            if (b8gVar2 != null) {
                b8gVar2.R = -1;
                b8gVar2.S = -1;
                b8gVar2.F = null;
                b8gVar2.L = null;
                b8gVar2.P = 0.0d;
                b8gVar2.E();
                b8gVar2.M = false;
                b8gVar2.Q = null;
                b8gVar = b8gVar2;
            }
            if (b8gVar != null) {
                B();
                try {
                    try {
                        ((jyd) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    pr6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        pr6Var.b("already disposed, so short-circuiting", new Object[0]);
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
        k7g k7gVar = new k7g(this);
        this.K = k7gVar;
        bundle.putParcelable("listener", new BinderWrapper(k7gVar));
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
    public final void s(tx2 tx2Var) {
        super.s(tx2Var);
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

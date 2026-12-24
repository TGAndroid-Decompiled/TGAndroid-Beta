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
public final class a0g extends k65 {
    public static final ql6 X = new ql6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public vs F;
    public final CastDevice G;
    public final w0g H;
    public final HashMap I;
    public final Bundle J;
    public jzf K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public htd Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public a0g(Context context, Looper looper, eh4 eh4Var, CastDevice castDevice, w0g w0gVar, Bundle bundle, q65 q65Var, r65 r65Var) {
        super(10, eh4Var, q65Var, r65Var, context, looper);
        this.G = castDevice;
        this.H = w0gVar;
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
        uh0 uh0Var;
        synchronized (this.W) {
            uh0Var = (uh0) this.W.remove(Long.valueOf(j));
        }
        if (uh0Var != null) {
            uh0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        raf.i(castDevice, "device should not be null");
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
        if (queryLocalInterface instanceof cqd) {
            return (cqd) queryLocalInterface;
        }
        return new cqd(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        ql6 ql6Var = X;
        ql6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        jzf jzfVar = this.K;
        a0g a0gVar = null;
        this.K = null;
        if (jzfVar != null) {
            a0g a0gVar2 = (a0g) jzfVar.c.getAndSet(null);
            if (a0gVar2 != null) {
                a0gVar2.R = -1;
                a0gVar2.S = -1;
                a0gVar2.F = null;
                a0gVar2.L = null;
                a0gVar2.P = 0.0d;
                a0gVar2.E();
                a0gVar2.M = false;
                a0gVar2.Q = null;
                a0gVar = a0gVar2;
            }
            if (a0gVar != null) {
                B();
                try {
                    try {
                        ((cqd) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    ql6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        ql6Var.b("already disposed, so short-circuiting", new Object[0]);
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
        jzf jzfVar = new jzf(this);
        this.K = jzfVar;
        bundle.putParcelable("listener", new BinderWrapper(jzfVar));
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
    public final void s(kv2 kv2Var) {
        super.s(kv2Var);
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

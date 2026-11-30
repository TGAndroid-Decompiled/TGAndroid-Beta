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
public final class lof extends a15 {
    public static final mf6 X = new mf6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public wr F;
    public final CastDevice G;
    public final hpf H;
    public final HashMap I;
    public final Bundle J;
    public unf K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public rhd Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public lof(Context context, Looper looper, f0c f0cVar, CastDevice castDevice, hpf hpfVar, Bundle bundle, h15 h15Var, i15 i15Var) {
        super(10, h15Var, i15Var, f0cVar, context, looper);
        this.G = castDevice;
        this.H = hpfVar;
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
        kg0 kg0Var;
        synchronized (this.W) {
            kg0Var = (kg0) this.W.remove(Long.valueOf(j));
        }
        if (kg0Var != null) {
            kg0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        vye.i(castDevice, "device should not be null");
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
        if (queryLocalInterface instanceof ned) {
            return (ned) queryLocalInterface;
        }
        return new ned(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        mf6 mf6Var = X;
        mf6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        unf unfVar = this.K;
        lof lofVar = null;
        this.K = null;
        if (unfVar != null) {
            lof lofVar2 = (lof) unfVar.c.getAndSet(null);
            if (lofVar2 != null) {
                lofVar2.R = -1;
                lofVar2.S = -1;
                lofVar2.F = null;
                lofVar2.L = null;
                lofVar2.P = 0.0d;
                lofVar2.E();
                lofVar2.M = false;
                lofVar2.Q = null;
                lofVar = lofVar2;
            }
            if (lofVar != null) {
                B();
                try {
                    try {
                        ((ned) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    mf6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        mf6Var.b("already disposed, so short-circuiting", new Object[0]);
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
        unf unfVar = new unf(this);
        this.K = unfVar;
        bundle.putParcelable("listener", new BinderWrapper(unfVar));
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
    public final void s(ft2 ft2Var) {
        super.s(ft2Var);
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

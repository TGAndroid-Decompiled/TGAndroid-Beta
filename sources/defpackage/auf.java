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
public final class auf extends c45 {
    public static final zi6 X = new zi6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public os F;
    public final CastDevice G;
    public final xuf H;
    public final HashMap I;
    public final Bundle J;
    public jtf K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public hnd Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public auf(Context context, Looper looper, ng4 ng4Var, CastDevice castDevice, xuf xufVar, Bundle bundle, j45 j45Var, k45 k45Var) {
        super(10, ng4Var, j45Var, k45Var, context, looper);
        this.G = castDevice;
        this.H = xufVar;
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
        nh0 nh0Var;
        synchronized (this.W) {
            nh0Var = (nh0) this.W.remove(Long.valueOf(j));
        }
        if (nh0Var != null) {
            nh0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        r4f.i(castDevice, "device should not be null");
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
        if (queryLocalInterface instanceof ckd) {
            return (ckd) queryLocalInterface;
        }
        return new ckd(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        zi6 zi6Var = X;
        zi6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        jtf jtfVar = this.K;
        auf aufVar = null;
        this.K = null;
        if (jtfVar != null) {
            auf aufVar2 = (auf) jtfVar.c.getAndSet(null);
            if (aufVar2 != null) {
                aufVar2.R = -1;
                aufVar2.S = -1;
                aufVar2.F = null;
                aufVar2.L = null;
                aufVar2.P = 0.0d;
                aufVar2.E();
                aufVar2.M = false;
                aufVar2.Q = null;
                aufVar = aufVar2;
            }
            if (aufVar != null) {
                B();
                try {
                    try {
                        ((ckd) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    zi6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        zi6Var.b("already disposed, so short-circuiting", new Object[0]);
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
        jtf jtfVar = new jtf(this);
        this.K = jtfVar;
        bundle.putParcelable("listener", new BinderWrapper(jtfVar));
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
    public final void s(wu2 wu2Var) {
        super.s(wu2Var);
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

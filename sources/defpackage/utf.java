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
public final class utf extends w35 {
    public static final ui6 X = new ui6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public js F;
    public final CastDevice G;
    public final ruf H;
    public final HashMap I;
    public final Bundle J;
    public dtf K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public cnd Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public utf(Context context, Looper looper, jg4 jg4Var, CastDevice castDevice, ruf rufVar, Bundle bundle, d45 d45Var, e45 e45Var) {
        super(10, jg4Var, d45Var, e45Var, context, looper);
        this.G = castDevice;
        this.H = rufVar;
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
        jh0 jh0Var;
        synchronized (this.W) {
            jh0Var = (jh0) this.W.remove(Long.valueOf(j));
        }
        if (jh0Var != null) {
            jh0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        n4f.i(castDevice, "device should not be null");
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
        if (queryLocalInterface instanceof wjd) {
            return (wjd) queryLocalInterface;
        }
        return new wjd(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        ui6 ui6Var = X;
        ui6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        dtf dtfVar = this.K;
        utf utfVar = null;
        this.K = null;
        if (dtfVar != null) {
            utf utfVar2 = (utf) dtfVar.c.getAndSet(null);
            if (utfVar2 != null) {
                utfVar2.R = -1;
                utfVar2.S = -1;
                utfVar2.F = null;
                utfVar2.L = null;
                utfVar2.P = 0.0d;
                utfVar2.E();
                utfVar2.M = false;
                utfVar2.Q = null;
                utfVar = utfVar2;
            }
            if (utfVar != null) {
                B();
                try {
                    try {
                        ((wjd) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    ui6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        ui6Var.b("already disposed, so short-circuiting", new Object[0]);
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
        dtf dtfVar = new dtf(this);
        this.K = dtfVar;
        bundle.putParcelable("listener", new BinderWrapper(dtfVar));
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
    public final void s(su2 su2Var) {
        super.s(su2Var);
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

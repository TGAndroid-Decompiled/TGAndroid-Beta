package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class v6e extends k65 {
    public final nxa F;
    public final nxa G;
    public final nxa H;

    public v6e(eh4 eh4Var, q65 q65Var, r65 r65Var, Context context, Looper looper) {
        super(23, eh4Var, q65Var, r65Var, context, looper);
        this.F = new nxa(0);
        this.G = new nxa(0);
        this.H = new nxa(0);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof bmf) {
            return (bmf) queryLocalInterface;
        }
        return new iid(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override
    public final vb4[] f() {
        return w3e.a;
    }

    @Override
    public final int i() {
        return 11717000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override
    public final void t(int i) {
        super.t(i);
        synchronized (this.F) {
            this.F.clear();
        }
        synchronized (this.G) {
            this.G.clear();
        }
        synchronized (this.H) {
            this.H.clear();
        }
    }

    @Override
    public final boolean x() {
        return true;
    }
}

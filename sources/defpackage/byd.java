package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class byd extends s25 {
    public final vqa F;
    public final vqa G;
    public final vqa H;

    public byd(df4 df4Var, z25 z25Var, a35 a35Var, Context context, Looper looper) {
        super(23, df4Var, z25Var, a35Var, context, looper);
        this.F = new vqa(0);
        this.G = new vqa(0);
        this.H = new vqa(0);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof idf) {
            return (idf) queryLocalInterface;
        }
        return new o9d(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override
    public final ga4[] f() {
        return fvd.a;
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

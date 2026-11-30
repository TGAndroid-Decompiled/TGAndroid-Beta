package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class q17 implements bz6 {
    public final jm5 a;
    public final int b;

    public q17(jm5 jm5Var, int i) {
        this.a = jm5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, ada adaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = adaVar.a();
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, a);
            lte.a(obtain, bundle);
            im5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            im5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            im5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, z46 z46Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(z46.d, z46Var.a);
        bundle.putLong(z46.e, z46Var.b);
        bundle.putBundle(z46.g, z46Var.c.a());
        bundle.putInt(z46.f, 4);
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, bundle);
            im5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        h3f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == q17.class) {
            return Objects.equals(this.a.asBinder(), ((q17) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, jj8 jj8Var) {
        Bundle b = jj8Var.b();
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, b);
            im5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void g(int i, zda zdaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(zda.e, zdaVar.a);
        bundle.putBundle(zda.f, zdaVar.b);
        bundle.putLong(zda.g, zdaVar.c);
        mda mdaVar = zdaVar.d;
        if (mdaVar != null) {
            bundle.putBundle(zda.h, mdaVar.a());
        }
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, bundle);
            im5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, uj8 uj8Var, jj8 jj8Var, boolean z, boolean z2) {
        boolean z3;
        ?? r3;
        Parcel obtain;
        boolean z4 = false;
        int i2 = this.b;
        if (i2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0f.p(z3);
        if (!z && jj8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !jj8Var.a(30)) {
            z4 = true;
        }
        jm5 jm5Var = this.a;
        if (i2 >= 2) {
            Bundle f = uj8Var.e(jj8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(tj8.a, r3);
            bundle.putBoolean(tj8.b, z4);
            im5 im5Var = (im5) jm5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                lte.a(obtain, f);
                lte.a(obtain, bundle);
                im5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = uj8Var.e(jj8Var, z, true).f(i2);
        im5 im5Var2 = (im5) jm5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, f2);
            obtain.writeInt(r3);
            im5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, wda wdaVar, boolean z, boolean z2, int i2) {
        Bundle b = wdaVar.a(z, z2).b(i2);
        im5 im5Var = (im5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            lte.a(obtain, b);
            im5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

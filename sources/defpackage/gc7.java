package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class gc7 implements r97 {
    public final nw5 a;
    public final int b;

    public gc7(nw5 nw5Var, int i) {
        this.a = nw5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, dra draVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = draVar.a();
        mw5 mw5Var = (mw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hcf.a(obtain, a);
            hcf.a(obtain, bundle);
            mw5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        mw5 mw5Var = (mw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            mw5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        mw5 mw5Var = (mw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            mw5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, wf6 wf6Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(wf6.d, wf6Var.a);
        bundle.putLong(wf6.e, wf6Var.b);
        bundle.putBundle(wf6.g, wf6Var.c.a());
        bundle.putInt(wf6.f, 4);
        mw5 mw5Var = (mw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hcf.a(obtain, bundle);
            mw5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        zlf.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == gc7.class) {
            return Objects.equals(this.a.asBinder(), ((gc7) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, aw8 aw8Var) {
        Bundle b = aw8Var.b();
        mw5 mw5Var = (mw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hcf.a(obtain, b);
            mw5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, csa csaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(csa.e, csaVar.a);
        bundle.putBundle(csa.f, csaVar.b);
        bundle.putLong(csa.g, csaVar.c);
        pra praVar = csaVar.d;
        if (praVar != null) {
            bundle.putBundle(csa.h, praVar.a());
        }
        mw5 mw5Var = (mw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hcf.a(obtain, bundle);
            mw5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, lw8 lw8Var, aw8 aw8Var, boolean z, boolean z2) {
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
        tjf.q(z3);
        if (!z && aw8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !aw8Var.a(30)) {
            z4 = true;
        }
        nw5 nw5Var = this.a;
        if (i2 >= 2) {
            Bundle f = lw8Var.e(aw8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(kw8.a, r3);
            bundle.putBoolean(kw8.b, z4);
            mw5 mw5Var = (mw5) nw5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                hcf.a(obtain, f);
                hcf.a(obtain, bundle);
                mw5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = lw8Var.e(aw8Var, z, true).f(i2);
        mw5 mw5Var2 = (mw5) nw5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hcf.a(obtain, f2);
            obtain.writeInt(r3);
            mw5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    @Override
    public final void j(int i, zra zraVar, boolean z, boolean z2, int i2) {
        Bundle b = zraVar.a(z, z2).b(i2);
        mw5 mw5Var = (mw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hcf.a(obtain, b);
            mw5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

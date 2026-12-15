package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class p57 implements z27 {
    public final pq5 a;
    public final int b;

    public p57(pq5 pq5Var, int i) {
        this.a = pq5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, mia miaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = miaVar.a();
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, a);
            d0f.a(obtain, bundle);
            oq5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oq5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            oq5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, j96 j96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(j96.d, j96Var.a);
        bundle.putLong(j96.e, j96Var.b);
        bundle.putBundle(j96.g, j96Var.c.a());
        bundle.putInt(j96.f, 4);
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, bundle);
            oq5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        y9f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == p57.class) {
            return Objects.equals(this.a.asBinder(), ((p57) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, to8 to8Var) {
        Bundle b = to8Var.b();
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, b);
            oq5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void g(int i, mja mjaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(mja.e, mjaVar.a);
        bundle.putBundle(mja.f, mjaVar.b);
        bundle.putLong(mja.g, mjaVar.c);
        yia yiaVar = mjaVar.d;
        if (yiaVar != null) {
            bundle.putBundle(mja.h, yiaVar.a());
        }
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, bundle);
            oq5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, ep8 ep8Var, to8 to8Var, boolean z, boolean z2) {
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
        k7f.p(z3);
        if (!z && to8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !to8Var.a(30)) {
            z4 = true;
        }
        pq5 pq5Var = this.a;
        if (i2 >= 2) {
            Bundle f = ep8Var.e(to8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(dp8.a, r3);
            bundle.putBoolean(dp8.b, z4);
            oq5 oq5Var = (oq5) pq5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                d0f.a(obtain, f);
                d0f.a(obtain, bundle);
                oq5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = ep8Var.e(to8Var, z, true).f(i2);
        oq5 oq5Var2 = (oq5) pq5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, f2);
            obtain.writeInt(r3);
            oq5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, ija ijaVar, boolean z, boolean z2, int i2) {
        Bundle b = ijaVar.a(z, z2).b(i2);
        oq5 oq5Var = (oq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            d0f.a(obtain, b);
            oq5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class q57 implements b37 {
    public final tq5 a;
    public final int b;

    public q57(tq5 tq5Var, int i) {
        this.a = tq5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, nha nhaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = nhaVar.a();
        sq5 sq5Var = (sq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            knh.a(obtain, a);
            knh.a(obtain, bundle);
            sq5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        sq5 sq5Var = (sq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            sq5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        sq5 sq5Var = (sq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            sq5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, p96 p96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(p96.d, p96Var.a);
        bundle.putLong(p96.e, p96Var.b);
        bundle.putBundle(p96.g, p96Var.c.a());
        bundle.putInt(p96.f, 4);
        sq5 sq5Var = (sq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            knh.a(obtain, bundle);
            sq5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        ixh.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == q57.class) {
            return Objects.equals(this.a.asBinder(), ((q57) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, lo8 lo8Var) {
        Bundle b = lo8Var.b();
        sq5 sq5Var = (sq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            knh.a(obtain, b);
            sq5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, mia miaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(mia.e, miaVar.a);
        bundle.putBundle(mia.f, miaVar.b);
        bundle.putLong(mia.g, miaVar.c);
        zha zhaVar = miaVar.d;
        if (zhaVar != null) {
            bundle.putBundle(mia.h, zhaVar.a());
        }
        sq5 sq5Var = (sq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            knh.a(obtain, bundle);
            sq5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void n(int i, wo8 wo8Var, lo8 lo8Var, boolean z, boolean z2) {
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
        evh.q(z3);
        if (!z && lo8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !lo8Var.a(30)) {
            z4 = true;
        }
        tq5 tq5Var = this.a;
        if (i2 >= 2) {
            Bundle f = wo8Var.e(lo8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(vo8.a, r3);
            bundle.putBoolean(vo8.b, z4);
            sq5 sq5Var = (sq5) tq5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                knh.a(obtain, f);
                knh.a(obtain, bundle);
                sq5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = wo8Var.e(lo8Var, z, true).f(i2);
        sq5 sq5Var2 = (sq5) tq5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            knh.a(obtain, f2);
            obtain.writeInt(r3);
            sq5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    @Override
    public final void o(int i, jia jiaVar, boolean z, boolean z2, int i2) {
        Bundle b = jiaVar.a(z, z2).b(i2);
        sq5 sq5Var = (sq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            knh.a(obtain, b);
            sq5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

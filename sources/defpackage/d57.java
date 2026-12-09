package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class d57 implements o27 {
    public final tp5 a;
    public final int b;

    public d57(tp5 tp5Var, int i) {
        this.a = tp5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, hha hhaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = hhaVar.a();
        sp5 sp5Var = (sp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cye.a(obtain, a);
            cye.a(obtain, bundle);
            sp5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        sp5 sp5Var = (sp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            sp5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        sp5 sp5Var = (sp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            sp5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, n86 n86Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(n86.d, n86Var.a);
        bundle.putLong(n86.e, n86Var.b);
        bundle.putBundle(n86.g, n86Var.c.a());
        bundle.putInt(n86.f, 4);
        sp5 sp5Var = (sp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cye.a(obtain, bundle);
            sp5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        d8f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == d57.class) {
            return Objects.equals(this.a.asBinder(), ((d57) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, ao8 ao8Var) {
        Bundle b = ao8Var.b();
        sp5 sp5Var = (sp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cye.a(obtain, b);
            sp5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void g(int i, gia giaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(gia.e, giaVar.a);
        bundle.putBundle(gia.f, giaVar.b);
        bundle.putLong(gia.g, giaVar.c);
        tha thaVar = giaVar.d;
        if (thaVar != null) {
            bundle.putBundle(gia.h, thaVar.a());
        }
        sp5 sp5Var = (sp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cye.a(obtain, bundle);
            sp5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, lo8 lo8Var, ao8 ao8Var, boolean z, boolean z2) {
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
        p5f.p(z3);
        if (!z && ao8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !ao8Var.a(30)) {
            z4 = true;
        }
        tp5 tp5Var = this.a;
        if (i2 >= 2) {
            Bundle f = lo8Var.e(ao8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(ko8.a, r3);
            bundle.putBoolean(ko8.b, z4);
            sp5 sp5Var = (sp5) tp5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                cye.a(obtain, f);
                cye.a(obtain, bundle);
                sp5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = lo8Var.e(ao8Var, z, true).f(i2);
        sp5 sp5Var2 = (sp5) tp5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cye.a(obtain, f2);
            obtain.writeInt(r3);
            sp5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, dia diaVar, boolean z, boolean z2, int i2) {
        Bundle b = diaVar.a(z, z2).b(i2);
        sp5 sp5Var = (sp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cye.a(obtain, b);
            sp5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

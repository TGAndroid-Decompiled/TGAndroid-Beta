package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class o27 implements zz6 {
    public final gn5 a;
    public final int b;

    public o27(gn5 gn5Var, int i) {
        this.a = gn5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, fea feaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = feaVar.a();
        fn5 fn5Var = (fn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pue.a(obtain, a);
            pue.a(obtain, bundle);
            fn5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        fn5 fn5Var = (fn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            fn5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        fn5 fn5Var = (fn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            fn5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, w56 w56Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(w56.d, w56Var.a);
        bundle.putLong(w56.e, w56Var.b);
        bundle.putBundle(w56.g, w56Var.c.a());
        bundle.putInt(w56.f, 4);
        fn5 fn5Var = (fn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pue.a(obtain, bundle);
            fn5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        l4f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == o27.class) {
            return Objects.equals(this.a.asBinder(), ((o27) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, pk8 pk8Var) {
        Bundle b = pk8Var.b();
        fn5 fn5Var = (fn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pue.a(obtain, b);
            fn5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void g(int i, efa efaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(efa.e, efaVar.a);
        bundle.putBundle(efa.f, efaVar.b);
        bundle.putLong(efa.g, efaVar.c);
        rea reaVar = efaVar.d;
        if (reaVar != null) {
            bundle.putBundle(efa.h, reaVar.a());
        }
        fn5 fn5Var = (fn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pue.a(obtain, bundle);
            fn5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, al8 al8Var, pk8 pk8Var, boolean z, boolean z2) {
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
        y1f.p(z3);
        if (!z && pk8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !pk8Var.a(30)) {
            z4 = true;
        }
        gn5 gn5Var = this.a;
        if (i2 >= 2) {
            Bundle f = al8Var.e(pk8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(zk8.a, r3);
            bundle.putBoolean(zk8.b, z4);
            fn5 fn5Var = (fn5) gn5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                pue.a(obtain, f);
                pue.a(obtain, bundle);
                fn5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = al8Var.e(pk8Var, z, true).f(i2);
        fn5 fn5Var2 = (fn5) gn5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pue.a(obtain, f2);
            obtain.writeInt(r3);
            fn5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, bfa bfaVar, boolean z, boolean z2, int i2) {
        Bundle b = bfaVar.a(z, z2).b(i2);
        fn5 fn5Var = (fn5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pue.a(obtain, b);
            fn5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

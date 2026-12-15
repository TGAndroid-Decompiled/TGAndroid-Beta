package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class s57 implements c37 {
    public final sq5 a;
    public final int b;

    public s57(sq5 sq5Var, int i) {
        this.a = sq5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, pia piaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = piaVar.a();
        rq5 rq5Var = (rq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h0f.a(obtain, a);
            h0f.a(obtain, bundle);
            rq5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        rq5 rq5Var = (rq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            rq5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        rq5 rq5Var = (rq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            rq5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, m96 m96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(m96.d, m96Var.a);
        bundle.putLong(m96.e, m96Var.b);
        bundle.putBundle(m96.g, m96Var.c.a());
        bundle.putInt(m96.f, 4);
        rq5 rq5Var = (rq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h0f.a(obtain, bundle);
            rq5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        caf.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == s57.class) {
            return Objects.equals(this.a.asBinder(), ((s57) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, wo8 wo8Var) {
        Bundle b = wo8Var.b();
        rq5 rq5Var = (rq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h0f.a(obtain, b);
            rq5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void g(int i, pja pjaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(pja.e, pjaVar.a);
        bundle.putBundle(pja.f, pjaVar.b);
        bundle.putLong(pja.g, pjaVar.c);
        bja bjaVar = pjaVar.d;
        if (bjaVar != null) {
            bundle.putBundle(pja.h, bjaVar.a());
        }
        rq5 rq5Var = (rq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h0f.a(obtain, bundle);
            rq5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, hp8 hp8Var, wo8 wo8Var, boolean z, boolean z2) {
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
        o7f.p(z3);
        if (!z && wo8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !wo8Var.a(30)) {
            z4 = true;
        }
        sq5 sq5Var = this.a;
        if (i2 >= 2) {
            Bundle f = hp8Var.e(wo8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(gp8.a, r3);
            bundle.putBoolean(gp8.b, z4);
            rq5 rq5Var = (rq5) sq5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                h0f.a(obtain, f);
                h0f.a(obtain, bundle);
                rq5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = hp8Var.e(wo8Var, z, true).f(i2);
        rq5 rq5Var2 = (rq5) sq5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h0f.a(obtain, f2);
            obtain.writeInt(r3);
            rq5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, lja ljaVar, boolean z, boolean z2, int i2) {
        Bundle b = ljaVar.a(z, z2).b(i2);
        rq5 rq5Var = (rq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h0f.a(obtain, b);
            rq5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

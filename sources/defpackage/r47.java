package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class r47 implements c27 {
    public final sp5 a;
    public final int b;

    public r47(sp5 sp5Var, int i) {
        this.a = sp5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, zga zgaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = zgaVar.a();
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, a);
            txe.a(obtain, bundle);
            rp5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            rp5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            rp5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, l86 l86Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(l86.d, l86Var.a);
        bundle.putLong(l86.e, l86Var.b);
        bundle.putBundle(l86.g, l86Var.c.a());
        bundle.putInt(l86.f, 4);
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, bundle);
            rp5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        u7f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == r47.class) {
            return Objects.equals(this.a.asBinder(), ((r47) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, qn8 qn8Var) {
        Bundle b = qn8Var.b();
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, b);
            rp5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void g(int i, yha yhaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(yha.e, yhaVar.a);
        bundle.putBundle(yha.f, yhaVar.b);
        bundle.putLong(yha.g, yhaVar.c);
        lha lhaVar = yhaVar.d;
        if (lhaVar != null) {
            bundle.putBundle(yha.h, lhaVar.a());
        }
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, bundle);
            rp5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, bo8 bo8Var, qn8 qn8Var, boolean z, boolean z2) {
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
        g5f.p(z3);
        if (!z && qn8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !qn8Var.a(30)) {
            z4 = true;
        }
        sp5 sp5Var = this.a;
        if (i2 >= 2) {
            Bundle f = bo8Var.e(qn8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(ao8.a, r3);
            bundle.putBoolean(ao8.b, z4);
            rp5 rp5Var = (rp5) sp5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                txe.a(obtain, f);
                txe.a(obtain, bundle);
                rp5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = bo8Var.e(qn8Var, z, true).f(i2);
        rp5 rp5Var2 = (rp5) sp5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, f2);
            obtain.writeInt(r3);
            rp5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, vha vhaVar, boolean z, boolean z2, int i2) {
        Bundle b = vhaVar.a(z, z2).b(i2);
        rp5 rp5Var = (rp5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            txe.a(obtain, b);
            rp5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

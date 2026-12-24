package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class vc7 implements ga7 {
    public final rw5 a;
    public final int b;

    public vc7(rw5 rw5Var, int i) {
        this.a = rw5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, dsa dsaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = dsaVar.a();
        qw5 qw5Var = (qw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pdf.a(obtain, a);
            pdf.a(obtain, bundle);
            qw5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        qw5 qw5Var = (qw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            qw5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        qw5 qw5Var = (qw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            qw5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, zf6 zf6Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(zf6.d, zf6Var.a);
        bundle.putLong(zf6.e, zf6Var.b);
        bundle.putBundle(zf6.g, zf6Var.c.a());
        bundle.putInt(zf6.f, 4);
        qw5 qw5Var = (qw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pdf.a(obtain, bundle);
            qw5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        gnf.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == vc7.class) {
            return Objects.equals(this.a.asBinder(), ((vc7) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, ax8 ax8Var) {
        Bundle b = ax8Var.b();
        qw5 qw5Var = (qw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pdf.a(obtain, b);
            qw5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, cta ctaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(cta.e, ctaVar.a);
        bundle.putBundle(cta.f, ctaVar.b);
        bundle.putLong(cta.g, ctaVar.c);
        psa psaVar = ctaVar.d;
        if (psaVar != null) {
            bundle.putBundle(cta.h, psaVar.a());
        }
        qw5 qw5Var = (qw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pdf.a(obtain, bundle);
            qw5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, lx8 lx8Var, ax8 ax8Var, boolean z, boolean z2) {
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
        alf.q(z3);
        if (!z && ax8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !ax8Var.a(30)) {
            z4 = true;
        }
        rw5 rw5Var = this.a;
        if (i2 >= 2) {
            Bundle f = lx8Var.e(ax8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(kx8.a, r3);
            bundle.putBoolean(kx8.b, z4);
            qw5 qw5Var = (qw5) rw5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                pdf.a(obtain, f);
                pdf.a(obtain, bundle);
                qw5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = lx8Var.e(ax8Var, z, true).f(i2);
        qw5 qw5Var2 = (qw5) rw5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pdf.a(obtain, f2);
            obtain.writeInt(r3);
            qw5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    @Override
    public final void j(int i, zsa zsaVar, boolean z, boolean z2, int i2) {
        Bundle b = zsaVar.a(z, z2).b(i2);
        qw5 qw5Var = (qw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            pdf.a(obtain, b);
            qw5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

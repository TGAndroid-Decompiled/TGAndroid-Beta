package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
public abstract class k88 {
    public static final kf3 a = new kf3("UNDEFINED", (byte) 2);
    public static final kf3 b = new kf3("REUSABLE_CLAIMED", (byte) 2);

    public static qrc a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 != null) {
                bundle2.setClassLoader(k88.class.getClassLoader());
                Parcelable parcelable = bundle2.getParcelable("a");
                if (parcelable instanceof ParcelImpl) {
                    return ((ParcelImpl) parcelable).a;
                }
                throw new IllegalArgumentException("Invalid parcel");
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final void b(nz2 nz2Var, Object obj) {
        Object hs2Var;
        vlc vlcVar;
        if (nz2Var instanceof bs3) {
            bs3 bs3Var = (bs3) nz2Var;
            d03 d03Var = bs3Var.d;
            oz2 oz2Var = bs3Var.e;
            Throwable a2 = bp9.a(obj);
            if (a2 == null) {
                hs2Var = obj;
            } else {
                hs2Var = new hs2(a2, false);
            }
            if (d03Var.e(oz2Var.getContext())) {
                bs3Var.f = hs2Var;
                bs3Var.c = 1;
                d03Var.d(oz2Var.getContext(), bs3Var);
                return;
            }
            v74 a3 = y3c.a();
            if (a3.c >= 4294967296L) {
                bs3Var.f = hs2Var;
                bs3Var.c = 1;
                kt ktVar = a3.e;
                if (ktVar == null) {
                    ktVar = new kt();
                    a3.e = ktVar;
                }
                ktVar.addLast(bs3Var);
                return;
            }
            a3.h(true);
            try {
                f26 f26Var = (f26) oz2Var.getContext().get(nm5.c);
                if (f26Var != null && !f26Var.isActive()) {
                    bs3Var.resumeWith(jcf.a(f26Var.getCancellationException()));
                } else {
                    Object obj2 = bs3Var.h;
                    a03 context = oz2Var.getContext();
                    Object c = qwd.c(context, obj2);
                    if (c != qwd.a) {
                        vlcVar = ese.c(oz2Var, context, c);
                    } else {
                        vlcVar = null;
                    }
                    oz2Var.resumeWith(obj);
                    if (vlcVar == null || vlcVar.S()) {
                        qwd.a(context, c);
                    }
                }
                do {
                } while (a3.j());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        nz2Var.resumeWith(obj);
    }
}

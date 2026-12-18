package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
public abstract class hd8 {
    public static final cv3 a = new cv3("UNDEFINED", (byte) 3);
    public static final cv3 b = new cv3("REUSABLE_CLAIMED", (byte) 3);

    public static mxc a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 != null) {
                bundle2.setClassLoader(hd8.class.getClassLoader());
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

    public static final void b(v03 v03Var, Object obj) {
        Object ot2Var;
        wrc wrcVar;
        if (v03Var instanceof nu3) {
            nu3 nu3Var = (nu3) v03Var;
            l13 l13Var = nu3Var.d;
            w03 w03Var = nu3Var.e;
            Throwable a2 = du9.a(obj);
            if (a2 == null) {
                ot2Var = obj;
            } else {
                ot2Var = new ot2(a2, false);
            }
            if (l13Var.d(w03Var.getContext())) {
                nu3Var.f = ot2Var;
                nu3Var.c = 1;
                l13Var.c(w03Var.getContext(), nu3Var);
                return;
            }
            ua4 a3 = t9c.a();
            if (a3.c >= 4294967296L) {
                nu3Var.f = ot2Var;
                nu3Var.c = 1;
                lt ltVar = a3.e;
                if (ltVar == null) {
                    ltVar = new lt();
                    a3.e = ltVar;
                }
                ltVar.addLast(nu3Var);
                return;
            }
            a3.i(true);
            try {
                z66 z66Var = (z66) w03Var.getContext().get(bt7.b);
                if (z66Var != null && !z66Var.isActive()) {
                    nu3Var.resumeWith(wjf.a(z66Var.getCancellationException()));
                } else {
                    Object obj2 = nu3Var.h;
                    i13 context = w03Var.getContext();
                    Object c = r3e.c(context, obj2);
                    if (c != r3e.a) {
                        wrcVar = l0f.c(w03Var, context, c);
                    } else {
                        wrcVar = null;
                    }
                    w03Var.resumeWith(obj);
                    if (wrcVar == null || wrcVar.S()) {
                        r3e.a(context, c);
                    }
                }
                do {
                } while (a3.l());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        v03Var.resumeWith(obj);
    }
}

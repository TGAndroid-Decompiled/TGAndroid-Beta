package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;
public final class hle implements oi9, rne, hkd {
    public Object a;

    public hle(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long d = d();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + d);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        y1f y1fVar = new y1f((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = fwd.a;
        obtain.writeStrongBinder(y1fVar);
        obtain.writeInt(1);
        ((i84) this.a).writeToParcel(obtain, 0);
        ((wde) ((fff) obj).k()).a(obtain, 2);
    }

    public final void b(long j) {
        long d = d();
        if (d != j) {
            if (d != -1) {
                if (d == -2) {
                    d = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = zs8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(d);
            throw new IOException(o.toString());
        }
    }

    @Override
    public final void c(Bitmap bitmap) {
        ((qvf) this.a).e(3, bitmap);
    }

    public final long d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void e(int i, Object obj, zvf zvfVar) {
        ntf ntfVar = (ntf) this.a;
        ntfVar.i(i, 3);
        zvfVar.g((psf) obj, ntfVar.a);
        ntfVar.i(i, 4);
    }

    public final void f(int i, Object obj, zvf zvfVar) {
        psf psfVar = (psf) obj;
        ntf ntfVar = (ntf) this.a;
        ntfVar.j((i << 3) | 2);
        ntfVar.j(psfVar.a(zvfVar));
        zvfVar.g(psfVar, ntfVar.a);
    }

    @Override
    public final bqe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            rne rneVar = ((rne[]) this.a)[i];
            if (rneVar.zzc(cls)) {
                return rneVar.zzb(cls);
            }
        }
        gfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((rne[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

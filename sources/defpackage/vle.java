package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;
public final class vle implements ui9, foe, ukd {
    public Object a;

    public vle(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long c = c();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + c);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        m2f m2fVar = new m2f((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = twd.a;
        obtain.writeStrongBinder(m2fVar);
        obtain.writeInt(1);
        ((l84) this.a).writeToParcel(obtain, 0);
        ((kee) ((tff) obj).k()).a(obtain, 2);
    }

    public final void b(long j) {
        long c = c();
        if (c != j) {
            if (c != -1) {
                if (c == -2) {
                    c = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = ft8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(c);
            throw new IOException(o.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void d(int i, Object obj, nwf nwfVar) {
        buf bufVar = (buf) this.a;
        bufVar.i(i, 3);
        nwfVar.g((dtf) obj, bufVar.a);
        bufVar.i(i, 4);
    }

    public final void e(int i, Object obj, nwf nwfVar) {
        dtf dtfVar = (dtf) obj;
        buf bufVar = (buf) this.a;
        bufVar.j((i << 3) | 2);
        bufVar.j(dtfVar.a(nwfVar));
        nwfVar.g(dtfVar, bufVar.a);
    }

    @Override
    public final void f(Bitmap bitmap) {
        ((ewf) this.a).e(3, bitmap);
    }

    @Override
    public final pqe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            foe foeVar = ((foe[]) this.a)[i];
            if (foeVar.zzc(cls)) {
                return foeVar.zzb(cls);
            }
        }
        rfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((foe[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

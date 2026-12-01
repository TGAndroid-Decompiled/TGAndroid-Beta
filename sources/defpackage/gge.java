package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;
public final class gge implements ie9, qie, ffd {
    public Object a;

    public gge(Object obj) {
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
        ywe yweVar = new ywe((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = erd.a;
        obtain.writeStrongBinder(yweVar);
        obtain.writeInt(1);
        ((s64) this.a).writeToParcel(obtain, 0);
        ((v8e) ((eaf) obj).k()).a(obtain, 2);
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
            StringBuilder o = vo8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(d);
            throw new IOException(o.toString());
        }
    }

    @Override
    public final void c(Bitmap bitmap) {
        ((oqf) this.a).e(3, bitmap);
    }

    public final long d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void e(int i, Object obj, xqf xqfVar) {
        lof lofVar = (lof) this.a;
        lofVar.i(i, 3);
        xqfVar.g((nnf) obj, lofVar.a);
        lofVar.i(i, 4);
    }

    public final void f(int i, Object obj, xqf xqfVar) {
        nnf nnfVar = (nnf) obj;
        lof lofVar = (lof) this.a;
        lofVar.j((i << 3) | 2);
        lofVar.j(nnfVar.a(xqfVar));
        xqfVar.g(nnfVar, lofVar.a);
    }

    @Override
    public final ale zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            qie qieVar = ((qie[]) this.a)[i];
            if (qieVar.zzc(cls)) {
                return qieVar.zzb(cls);
            }
        }
        hic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((qie[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

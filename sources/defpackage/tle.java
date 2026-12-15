package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;
public final class tle implements si9, doe, skd {
    public Object a;

    public tle(Object obj) {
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
        k2f k2fVar = new k2f((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = rwd.a;
        obtain.writeStrongBinder(k2fVar);
        obtain.writeInt(1);
        ((l84) this.a).writeToParcel(obtain, 0);
        ((iee) ((rff) obj).k()).a(obtain, 2);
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
            StringBuilder o = dt8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, lwf lwfVar) {
        ztf ztfVar = (ztf) this.a;
        ztfVar.i(i, 3);
        lwfVar.g((btf) obj, ztfVar.a);
        ztfVar.i(i, 4);
    }

    public final void e(int i, Object obj, lwf lwfVar) {
        btf btfVar = (btf) obj;
        ztf ztfVar = (ztf) this.a;
        ztfVar.j((i << 3) | 2);
        ztfVar.j(btfVar.a(lwfVar));
        lwfVar.g(btfVar, ztfVar.a);
    }

    @Override
    public final void f(Bitmap bitmap) {
        ((cwf) this.a).e(3, bitmap);
    }

    @Override
    public final nqe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            doe doeVar = ((doe[]) this.a)[i];
            if (doeVar.zzc(cls)) {
                return doeVar.zzb(cls);
            }
        }
        pfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((doe[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

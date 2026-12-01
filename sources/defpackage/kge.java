package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;
public final class kge implements me9, uie, jfd {
    public Object a;

    public kge(Object obj) {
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
        cxe cxeVar = new cxe((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = ird.a;
        obtain.writeStrongBinder(cxeVar);
        obtain.writeInt(1);
        ((s64) this.a).writeToParcel(obtain, 0);
        ((z8e) ((iaf) obj).k()).a(obtain, 2);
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
            StringBuilder o = zo8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(d);
            throw new IOException(o.toString());
        }
    }

    @Override
    public final void c(Bitmap bitmap) {
        ((sqf) this.a).e(3, bitmap);
    }

    public final long d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void e(int i, Object obj, brf brfVar) {
        pof pofVar = (pof) this.a;
        pofVar.i(i, 3);
        brfVar.g((rnf) obj, pofVar.a);
        pofVar.i(i, 4);
    }

    public final void f(int i, Object obj, brf brfVar) {
        rnf rnfVar = (rnf) obj;
        pof pofVar = (pof) this.a;
        pofVar.j((i << 3) | 2);
        pofVar.j(rnfVar.a(brfVar));
        brfVar.g(rnfVar, pofVar.a);
    }

    @Override
    public final ele zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            uie uieVar = ((uie[]) this.a)[i];
            if (uieVar.zzc(cls)) {
                return uieVar.zzb(cls);
            }
        }
        nic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((uie[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

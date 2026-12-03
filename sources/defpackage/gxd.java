package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;
public final class gxd implements r9, bf9, sje, hgd {
    public Object a;

    public gxd(Object obj) {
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
        zxe zxeVar = new zxe((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = hsd.a;
        obtain.writeStrongBinder(zxeVar);
        obtain.writeInt(1);
        ((n74) this.a).writeToParcel(obtain, 0);
        ((x9e) ((hbf) obj).k()).a(obtain, 2);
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
            StringBuilder o = np8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, asf asfVar) {
        opf opfVar = (opf) this.a;
        opfVar.i(i, 3);
        asfVar.g((qof) obj, opfVar.a);
        opfVar.i(i, 4);
    }

    public final void e(int i, Object obj, ime imeVar) {
        k7e k7eVar = (k7e) this.a;
        k7eVar.m(i, 3);
        imeVar.f((a3e) obj, k7eVar.a);
        k7eVar.m(i, 4);
    }

    public final void f(int i, Object obj, asf asfVar) {
        qof qofVar = (qof) obj;
        opf opfVar = (opf) this.a;
        opfVar.j((i << 3) | 2);
        opfVar.j(qofVar.a(asfVar));
        asfVar.g(qofVar, opfVar.a);
    }

    @Override
    public final void g(Bitmap bitmap) {
        ((rrf) this.a).e(3, bitmap);
    }

    @Override
    public final void h(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = gsd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            gsd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void i(int i, Object obj, ime imeVar) {
        a3e a3eVar = (a3e) obj;
        k7e k7eVar = (k7e) this.a;
        k7eVar.o((i << 3) | 2);
        k7eVar.o(a3eVar.b(imeVar));
        imeVar.f(a3eVar, k7eVar.a);
    }

    @Override
    public final cme zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            sje sjeVar = ((sje[]) this.a)[i];
            if (sjeVar.zzc(cls)) {
                return sjeVar.zzb(cls);
            }
        }
        qkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((sje[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

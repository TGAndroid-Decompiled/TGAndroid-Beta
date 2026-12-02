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
public final class hxd implements r9, cf9, tje, igd {
    public Object a;

    public hxd(Object obj) {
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
        aye ayeVar = new aye((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = isd.a;
        obtain.writeStrongBinder(ayeVar);
        obtain.writeInt(1);
        ((n74) this.a).writeToParcel(obtain, 0);
        ((y9e) ((ibf) obj).k()).a(obtain, 2);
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
            StringBuilder o = op8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, bsf bsfVar) {
        ppf ppfVar = (ppf) this.a;
        ppfVar.i(i, 3);
        bsfVar.g((rof) obj, ppfVar.a);
        ppfVar.i(i, 4);
    }

    public final void e(int i, Object obj, jme jmeVar) {
        l7e l7eVar = (l7e) this.a;
        l7eVar.m(i, 3);
        jmeVar.f((b3e) obj, l7eVar.a);
        l7eVar.m(i, 4);
    }

    public final void f(int i, Object obj, bsf bsfVar) {
        rof rofVar = (rof) obj;
        ppf ppfVar = (ppf) this.a;
        ppfVar.j((i << 3) | 2);
        ppfVar.j(rofVar.a(bsfVar));
        bsfVar.g(rofVar, ppfVar.a);
    }

    @Override
    public final void g(Bitmap bitmap) {
        ((srf) this.a).e(3, bitmap);
    }

    @Override
    public final void h(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = hsd.e("ProxyBillingActivityV2", intent).a;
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
            hsd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void i(int i, Object obj, jme jmeVar) {
        b3e b3eVar = (b3e) obj;
        l7e l7eVar = (l7e) this.a;
        l7eVar.o((i << 3) | 2);
        l7eVar.o(b3eVar.b(jmeVar));
        jmeVar.f(b3eVar, l7eVar.a);
    }

    @Override
    public final dme zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            tje tjeVar = ((tje[]) this.a)[i];
            if (tjeVar.zzc(cls)) {
                return tjeVar.zzb(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((tje[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

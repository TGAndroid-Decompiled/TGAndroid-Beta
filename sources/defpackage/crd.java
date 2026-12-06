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
public final class crd implements t9, rg9, nle, cid {
    public Object a;

    public crd(Object obj) {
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
        uze uzeVar = new uze((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = cud.a;
        obtain.writeStrongBinder(uzeVar);
        obtain.writeInt(1);
        ((r74) this.a).writeToParcel(obtain, 0);
        ((sbe) ((cdf) obj).k()).a(obtain, 2);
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
            StringBuilder o = er8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, vtf vtfVar) {
        jrf jrfVar = (jrf) this.a;
        jrfVar.i(i, 3);
        vtfVar.c((lqf) obj, jrfVar.a);
        jrfVar.i(i, 4);
    }

    public final void e(int i, Object obj, doe doeVar) {
        f9e f9eVar = (f9e) this.a;
        f9eVar.m(i, 3);
        doeVar.f((v4e) obj, f9eVar.a);
        f9eVar.m(i, 4);
    }

    public final void f(int i, Object obj, vtf vtfVar) {
        lqf lqfVar = (lqf) obj;
        jrf jrfVar = (jrf) this.a;
        jrfVar.j((i << 3) | 2);
        jrfVar.j(lqfVar.a(vtfVar));
        vtfVar.c(lqfVar, jrfVar.a);
    }

    public final void g(int i, Object obj, doe doeVar) {
        v4e v4eVar = (v4e) obj;
        f9e f9eVar = (f9e) this.a;
        f9eVar.o((i << 3) | 2);
        f9eVar.o(v4eVar.b(doeVar));
        doeVar.f(v4eVar, f9eVar.a);
    }

    @Override
    public final void h(Bitmap bitmap) {
        ((mtf) this.a).e(3, bitmap);
    }

    @Override
    public final void j(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = bud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = s9Var.a;
        if (i2 != -1 || i != 0) {
            bud.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final xne zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            nle nleVar = ((nle[]) this.a)[i];
            if (nleVar.zzc(cls)) {
                return nleVar.zzb(cls);
            }
        }
        lec.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((nle[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

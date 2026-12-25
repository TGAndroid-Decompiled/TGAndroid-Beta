package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedList;
public final class mkd implements nm8, iq9, OnSuccessListener, u9, qze, nwd {
    public final byte a;
    public Object b;

    public mkd() {
        this.a = (byte) 11;
        this.b = new ArrayDeque(16);
    }

    public final void a(xg8 xg8Var) {
        ov2 ov2Var = (ov2) this.b;
        ov2Var.a = xg8Var;
        Iterator it = ((LinkedList) ov2Var.b).iterator();
        while (it.hasNext()) {
            ((otd) it.next()).b();
        }
        ((LinkedList) ov2Var.b).clear();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 4:
                cvd cvdVar = new cvd((TaskCompletionSource) obj2);
                zvd zvdVar = (zvd) ((fvd) obj).k();
                Parcel e = zvdVar.e();
                int i = kvd.a;
                e.writeStrongBinder(cvdVar);
                kvd.c(e, (dk0) this.b);
                zvdVar.f(e, 1);
                return;
            default:
                xdf xdfVar = new xdf((TaskCompletionSource) obj2, (byte) 0);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = g8e.a;
                obtain.writeStrongBinder(xdfVar);
                obtain.writeInt(1);
                ((mc4) this.b).writeToParcel(obtain, 0);
                ((wpe) ((drf) obj).k()).a(obtain, 2);
                return;
        }
    }

    public final void b() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long e = e();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + e);
    }

    public final void c(long j) {
        long e = e();
        if (e != j) {
            if (e != -1) {
                if (e == -2) {
                    e = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = k09.o(j, "expected non-string scope or scope ", " but found ");
            o.append(e);
            throw new IOException(o.toString());
        }
    }

    @Override
    public final Object d(vu9 vu9Var) {
        t9a t9aVar = (t9a) this.b;
        t9aVar.a = vu9Var;
        return t9aVar;
    }

    public final long e() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void f(int i, Object obj, w7g w7gVar) {
        k5g k5gVar = (k5g) this.b;
        k5gVar.i(i, 3);
        w7gVar.g((m4g) obj, k5gVar.a);
        k5gVar.i(i, 4);
    }

    public final void g(int i, Object obj, g2f g2fVar) {
        jne jneVar = (jne) this.b;
        jneVar.m(i, 3);
        g2fVar.a((zie) obj, jneVar.a);
        jneVar.m(i, 4);
    }

    @Override
    public final void h(Bitmap bitmap) {
        ((n7g) this.b).e(3, bitmap);
    }

    public final void i(int i, Object obj, w7g w7gVar) {
        m4g m4gVar = (m4g) obj;
        k5g k5gVar = (k5g) this.b;
        k5gVar.j((i << 3) | 2);
        k5gVar.j(m4gVar.a(w7gVar));
        w7gVar.g(m4gVar, k5gVar.a);
    }

    public final void j(int i, Object obj, g2f g2fVar) {
        zie zieVar = (zie) obj;
        jne jneVar = (jne) this.b;
        jneVar.o((i << 3) | 2);
        jneVar.o(zieVar.b(g2fVar));
        g2fVar.a(zieVar, jneVar.a);
    }

    @Override
    public final void onSuccess(Object obj) {
        g5e g5eVar = (g5e) this.b;
        g5eVar.h = (dsa) obj;
        vc1 vc1Var = g5eVar.g;
        if (vc1Var != null) {
            vc1Var.a();
        }
    }

    @Override
    public final void q(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = f8e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.R;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            f8e.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final a2f zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            qze qzeVar = ((qze[]) this.b)[i];
            if (qzeVar.zzc(cls)) {
                return qzeVar.zzb(cls);
            }
        }
        bid.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((qze[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public mkd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mkd(evd evdVar, dk0 dk0Var) {
        this.a = (byte) 4;
        this.b = dk0Var;
    }

    public mkd(byte b) {
        this.a = b;
    }

    public mkd(jne jneVar) {
        this.a = (byte) 8;
        Charset charset = oue.a;
        this.b = jneVar;
        jneVar.a = this;
    }

    public mkd(k5g k5gVar) {
        this.a = (byte) 14;
        Charset charset = h6g.a;
        this.b = k5gVar;
        k5gVar.a = this;
    }
}

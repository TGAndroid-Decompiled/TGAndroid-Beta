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
public final class ehd implements me8, vh9, OnSuccessListener, t9, gme, vid {
    public final byte a;
    public Object b;

    public ehd(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                return;
            default:
                this.b = new ArrayDeque(16);
                return;
        }
    }

    @Override
    public final Object B(em9 em9Var) {
        q0a q0aVar = (q0a) this.b;
        q0aVar.a = em9Var;
        return q0aVar;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long c = c();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + c);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 1:
                lhd lhdVar = new lhd((TaskCompletionSource) obj2);
                iid iidVar = (iid) ((ohd) obj).k();
                Parcel e = iidVar.e();
                int i = thd.a;
                e.writeStrongBinder(lhdVar);
                thd.c(e, (qi0) this.b);
                iidVar.f(e, 1);
                return;
            default:
                o0f o0fVar = new o0f((TaskCompletionSource) obj2, (byte) 0);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = uud.a;
                obtain.writeStrongBinder(o0fVar);
                obtain.writeInt(1);
                ((v74) this.b).writeToParcel(obtain, 0);
                ((lce) ((vdf) obj).k()).a(obtain, 2);
                return;
        }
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
            StringBuilder o = js8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(c);
            throw new IOException(o.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void d(int i, Object obj, ouf oufVar) {
        csf csfVar = (csf) this.b;
        csfVar.i(i, 3);
        oufVar.c((erf) obj, csfVar.a);
        csfVar.i(i, 4);
    }

    public final void e(int i, Object obj, woe woeVar) {
        y9e y9eVar = (y9e) this.b;
        y9eVar.m(i, 3);
        woeVar.b((o5e) obj, y9eVar.a);
        y9eVar.m(i, 4);
    }

    @Override
    public final void f(Bitmap bitmap) {
        ((fuf) this.b).e(3, bitmap);
    }

    public final void g(int i, Object obj, ouf oufVar) {
        erf erfVar = (erf) obj;
        csf csfVar = (csf) this.b;
        csfVar.j((i << 3) | 2);
        csfVar.j(erfVar.a(oufVar));
        oufVar.c(erfVar, csfVar.a);
    }

    public final void h(int i, Object obj, woe woeVar) {
        o5e o5eVar = (o5e) obj;
        y9e y9eVar = (y9e) this.b;
        y9eVar.o((i << 3) | 2);
        y9eVar.o(o5eVar.b(woeVar));
        woeVar.b(o5eVar, y9eVar.a);
    }

    @Override
    public final void onSuccess(Object obj) {
        vrd vrdVar = (vrd) this.b;
        vrdVar.h = (hia) obj;
        eb1 eb1Var = vrdVar.g;
        if (eb1Var != null) {
            eb1Var.a();
        }
    }

    @Override
    public final void q(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = tud.e("ProxyBillingActivityV2", intent).a;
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
            tud.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final qoe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            gme gmeVar = ((gme[]) this.b)[i];
            if (gmeVar.zzc(cls)) {
                return gmeVar.zzb(cls);
            }
        }
        ffc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((gme[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public ehd(nhd nhdVar, qi0 qi0Var) {
        this.a = (byte) 1;
        this.b = qi0Var;
    }

    public ehd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ehd(y9e y9eVar) {
        this.a = (byte) 5;
        Charset charset = dhe.a;
        this.b = y9eVar;
        y9eVar.a = this;
    }

    public ehd(csf csfVar) {
        this.a = (byte) 11;
        Charset charset = zsf.a;
        this.b = csfVar;
        csfVar.a = this;
    }
}

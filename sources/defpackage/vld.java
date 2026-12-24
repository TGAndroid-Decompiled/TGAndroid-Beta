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
public final class vld implements nn8, ir9, OnSuccessListener, u9, z0f, wxd {
    public final byte a;
    public Object b;

    public vld() {
        this.a = (byte) 11;
        this.b = new ArrayDeque(16);
    }

    @Override
    public final Object a(vv9 vv9Var) {
        taa taaVar = (taa) this.b;
        taaVar.a = vv9Var;
        return taaVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 4:
                lwd lwdVar = new lwd((TaskCompletionSource) obj2);
                ixd ixdVar = (ixd) ((owd) obj).k();
                Parcel e = ixdVar.e();
                int i = twd.a;
                e.writeStrongBinder(lwdVar);
                twd.c(e, (dk0) this.b);
                ixdVar.f(e, 1);
                return;
            default:
                gff gffVar = new gff((TaskCompletionSource) obj2, (byte) 0);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = p9e.a;
                obtain.writeStrongBinder(gffVar);
                obtain.writeInt(1);
                ((oc4) this.b).writeToParcel(obtain, 0);
                ((fre) ((msf) obj).k()).a(obtain, 2);
                return;
        }
    }

    public final void b(xh8 xh8Var) {
        qv2 qv2Var = (qv2) this.b;
        qv2Var.a = xh8Var;
        Iterator it = ((LinkedList) qv2Var.b).iterator();
        while (it.hasNext()) {
            ((xud) it.next()).b();
        }
        ((LinkedList) qv2Var.b).clear();
    }

    public final void c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long e = e();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + e);
    }

    public final void d(long j) {
        long e = e();
        if (e != j) {
            if (e != -1) {
                if (e == -2) {
                    e = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = j19.o(j, "expected non-string scope or scope ", " but found ");
            o.append(e);
            throw new IOException(o.toString());
        }
    }

    public final long e() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void f(int i, Object obj, f9g f9gVar) {
        t6g t6gVar = (t6g) this.b;
        t6gVar.i(i, 3);
        f9gVar.g((v5g) obj, t6gVar.a);
        t6gVar.i(i, 4);
    }

    public final void g(int i, Object obj, p3f p3fVar) {
        soe soeVar = (soe) this.b;
        soeVar.m(i, 3);
        p3fVar.a((ike) obj, soeVar.a);
        soeVar.m(i, 4);
    }

    @Override
    public final void h(Bitmap bitmap) {
        ((w8g) this.b).e(3, bitmap);
    }

    public final void i(int i, Object obj, f9g f9gVar) {
        v5g v5gVar = (v5g) obj;
        t6g t6gVar = (t6g) this.b;
        t6gVar.j((i << 3) | 2);
        t6gVar.j(v5gVar.a(f9gVar));
        f9gVar.g(v5gVar, t6gVar.a);
    }

    public final void j(int i, Object obj, p3f p3fVar) {
        ike ikeVar = (ike) obj;
        soe soeVar = (soe) this.b;
        soeVar.o((i << 3) | 2);
        soeVar.o(ikeVar.b(p3fVar));
        p3fVar.a(ikeVar, soeVar.a);
    }

    @Override
    public final void onSuccess(Object obj) {
        p6e p6eVar = (p6e) this.b;
        p6eVar.h = (dta) obj;
        xc1 xc1Var = p6eVar.g;
        if (xc1Var != null) {
            xc1Var.a();
        }
    }

    @Override
    public final void q(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = o9e.e("ProxyBillingActivityV2", intent).a;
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
            o9e.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final j3f zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            z0f z0fVar = ((z0f[]) this.b)[i];
            if (z0fVar.zzc(cls)) {
                return z0fVar.zzb(cls);
            }
        }
        yid.d("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((z0f[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public vld(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vld(nwd nwdVar, dk0 dk0Var) {
        this.a = (byte) 4;
        this.b = dk0Var;
    }

    public vld(byte b) {
        this.a = b;
    }

    public vld(soe soeVar) {
        this.a = (byte) 8;
        Charset charset = xve.a;
        this.b = soeVar;
        soeVar.a = this;
    }

    public vld(t6g t6gVar) {
        this.a = (byte) 14;
        Charset charset = q7g.a;
        this.b = t6gVar;
        t6gVar.a = this;
    }
}

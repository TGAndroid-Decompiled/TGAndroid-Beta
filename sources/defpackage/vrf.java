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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class vrf implements u3a, ff8, xh9, OnSuccessListener, s9, nah, j7g {
    public final byte a;
    public Object b;

    public vrf() {
        this.a = (byte) 12;
        this.b = new ArrayDeque(16);
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    public final void a(y7g y7gVar) {
        ts2 ts2Var = (ts2) this.b;
        ts2Var.a = y7gVar;
        Iterator it = ((LinkedList) ts2Var.b).iterator();
        while (it.hasNext()) {
            ((n4g) it.next()).b();
        }
        ((LinkedList) ts2Var.b).clear();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 5:
                a6g a6gVar = new a6g((TaskCompletionSource) obj2);
                x6g x6gVar = (x6g) ((d6g) obj).k();
                Parcel e = x6gVar.e();
                int i = i6g.a;
                e.writeStrongBinder(a6gVar);
                i6g.c(e, (hj0) this.b);
                x6gVar.f(e, 1);
                return;
            default:
                toh tohVar = new toh((TaskCompletionSource) obj2, (byte) 0);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = ejg.a;
                obtain.writeStrongBinder(tohVar);
                obtain.writeInt(1);
                ((s84) this.b).writeToParcel(obtain, 0);
                ((t0h) ((a2i) obj).k()).a(obtain, 2);
                return;
        }
    }

    public final void b() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long d = d();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + d);
    }

    public final void c(long j) {
        long d = d();
        if (d != j) {
            if (d != -1) {
                if (d == -2) {
                    d = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = vs8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(d);
            throw new IOException(o.toString());
        }
    }

    public final long d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void e(int i, Object obj, tii tiiVar) {
        hgi hgiVar = (hgi) this.b;
        hgiVar.i(i, 3);
        tiiVar.d((jfi) obj, hgiVar.a);
        hgiVar.i(i, 4);
    }

    @Override
    public final Object f(km9 km9Var) {
        w0a w0aVar = (w0a) this.b;
        w0aVar.a = km9Var;
        return w0aVar;
    }

    public final void g(int i, Object obj, cdh cdhVar) {
        gyg gygVar = (gyg) this.b;
        gygVar.m(i, 3);
        cdhVar.a((vtg) obj, gygVar.a);
        gygVar.m(i, 4);
    }

    public final void h(int i, Object obj, tii tiiVar) {
        jfi jfiVar = (jfi) obj;
        hgi hgiVar = (hgi) this.b;
        hgiVar.j((i << 3) | 2);
        hgiVar.j(jfiVar.a(tiiVar));
        tiiVar.d(jfiVar, hgiVar.a);
    }

    public final void i(int i, Object obj, cdh cdhVar) {
        vtg vtgVar = (vtg) obj;
        gyg gygVar = (gyg) this.b;
        gygVar.o((i << 3) | 2);
        gygVar.o(vtgVar.b(cdhVar));
        cdhVar.a(vtgVar, gygVar.a);
    }

    @Override
    public final void l(Bitmap bitmap) {
        ((kii) this.b).e(3, bitmap);
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final void onSuccess(Object obj) {
        dgg dggVar = (dgg) this.b;
        dggVar.h = (nia) obj;
        jb1 jb1Var = dggVar.g;
        if (jb1Var != null) {
            jb1Var.a();
        }
    }

    @Override
    public final void q(int i) {
        wrf wrfVar = (wrf) this.b;
        if (!wrfVar.r && i == wrfVar.N) {
            wrfVar.r0(wrfVar.R.getText().toString().trim());
        }
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void v(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = djg.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.R;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = r9Var.a;
        if (i2 != -1 || i != 0) {
            djg.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final wch zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            nah nahVar = ((nah[]) this.b)[i];
            if (nahVar.zzc(cls)) {
                return nahVar.zzb(cls);
            }
        }
        qwf.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((nah[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public vrf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vrf(c6g c6gVar, hj0 hj0Var) {
        this.a = (byte) 5;
        this.b = hj0Var;
    }

    public vrf(byte b) {
        this.a = b;
    }

    public vrf(gyg gygVar) {
        this.a = (byte) 9;
        Charset charset = l5h.a;
        this.b = gygVar;
        gygVar.a = this;
    }

    public vrf(hgi hgiVar) {
        this.a = (byte) 15;
        Charset charset = ehi.a;
        this.b = hgiVar;
        hgiVar.a = this;
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }
}

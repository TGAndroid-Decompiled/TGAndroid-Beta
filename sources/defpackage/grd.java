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
public final class grd implements bm8, qp9, OnSuccessListener, u9, lye, ivd {
    public final byte a;
    public Object b;

    public grd(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                return;
            default:
                this.b = new ArrayDeque(16);
                return;
        }
    }

    public final void a(e29 e29Var) {
        igc igcVar = (igc) this.b;
        igcVar.b = e29Var;
        Iterator it = ((LinkedList) igcVar.c).iterator();
        while (it.hasNext()) {
            ((ksd) it.next()).b();
        }
        ((LinkedList) igcVar.c).clear();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 3:
                ytd ytdVar = new ytd((TaskCompletionSource) obj2);
                vud vudVar = (vud) ((bud) obj).k();
                Parcel e = vudVar.e();
                int i = gud.a;
                e.writeStrongBinder(ytdVar);
                gud.c(e, (dj0) this.b);
                vudVar.f(e, 1);
                return;
            default:
                tcf tcfVar = new tcf((TaskCompletionSource) obj2, (byte) 0);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = a7e.a;
                obtain.writeStrongBinder(tcfVar);
                obtain.writeInt(1);
                ((ib4) this.b).writeToParcel(obtain, 0);
                ((qoe) ((zpf) obj).k()).a(obtain, 2);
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
            StringBuilder o = wz8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(e);
            throw new IOException(o.toString());
        }
    }

    @Override
    public final Object d(eu9 eu9Var) {
        f9a f9aVar = (f9a) this.b;
        f9aVar.a = eu9Var;
        return f9aVar;
    }

    public final long e() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void f(int i, Object obj, t6g t6gVar) {
        h4g h4gVar = (h4g) this.b;
        h4gVar.i(i, 3);
        t6gVar.g((j3g) obj, h4gVar.a);
        h4gVar.i(i, 4);
    }

    public final void g(int i, Object obj, b1f b1fVar) {
        dme dmeVar = (dme) this.b;
        dmeVar.m(i, 3);
        b1fVar.f((she) obj, dmeVar.a);
        dmeVar.m(i, 4);
    }

    @Override
    public final void h(Bitmap bitmap) {
        ((k6g) this.b).e(3, bitmap);
    }

    public final void i(int i, Object obj, t6g t6gVar) {
        j3g j3gVar = (j3g) obj;
        h4g h4gVar = (h4g) this.b;
        h4gVar.j((i << 3) | 2);
        h4gVar.j(j3gVar.a(t6gVar));
        t6gVar.g(j3gVar, h4gVar.a);
    }

    public final void j(int i, Object obj, b1f b1fVar) {
        she sheVar = (she) obj;
        dme dmeVar = (dme) this.b;
        dmeVar.o((i << 3) | 2);
        dmeVar.o(sheVar.b(b1fVar));
        b1fVar.f(sheVar, dmeVar.a);
    }

    @Override
    public final void onSuccess(Object obj) {
        a4e a4eVar = (a4e) this.b;
        a4eVar.h = (mra) obj;
        yb1 yb1Var = a4eVar.g;
        if (yb1Var != null) {
            yb1Var.a();
        }
    }

    @Override
    public final void s(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = z6e.e("ProxyBillingActivityV2", intent).a;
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
            z6e.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final v0f zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lye lyeVar = ((lye[]) this.b)[i];
            if (lyeVar.zzc(cls)) {
                return lyeVar.zzb(cls);
            }
        }
        nhc.i("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((lye[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public grd(aud audVar, dj0 dj0Var) {
        this.a = (byte) 3;
        this.b = dj0Var;
    }

    public grd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public grd(dme dmeVar) {
        this.a = (byte) 7;
        Charset charset = ite.a;
        this.b = dmeVar;
        dmeVar.a = this;
    }

    public grd(h4g h4gVar) {
        this.a = (byte) 13;
        Charset charset = e5g.a;
        this.b = h4gVar;
        h4gVar.a = this;
    }
}

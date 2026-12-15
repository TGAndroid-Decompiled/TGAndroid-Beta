package defpackage;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
public final class vid implements ri9, ohd, OnFailureListener, pe6, u9, hja {
    public final byte a;
    public Object b;

    public vid(bze bzeVar) {
        this.a = (byte) 9;
        Charset charset = w3f.a;
        this.b = bzeVar;
        bzeVar.a = this;
    }

    @Override
    public final void C(aia aiaVar, String str) {
        nxf nxfVar = new nxf(new jn8(7));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, nxfVar);
        cxf cxfVar = (cxf) mo2Var.e;
        j7f.h(cxfVar);
        cxfVar.a((af1) aiaVar);
        cxf cxfVar2 = (cxf) mo2Var.e;
        j7f.h(cxfVar2);
        String str2 = cxfVar2.k;
        if (str2 == null) {
            cxfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            cxfVar2.b(4);
        }
    }

    @Override
    public final void D(aia aiaVar, String str) {
        nxf nxfVar = new nxf(new jn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, nxfVar);
        cxf cxfVar = (cxf) mo2Var.e;
        j7f.h(cxfVar);
        cxfVar.a((af1) aiaVar);
        cxf cxfVar2 = (cxf) mo2Var.e;
        j7f.h(cxfVar2);
        String str2 = cxfVar2.k;
        if (str2 == null) {
            cxfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            cxfVar2.b(4);
        }
    }

    @Override
    public final void a(mv2 mv2Var) {
        cjd cjdVar = (cjd) this.b;
        ReentrantLock reentrantLock = cjdVar.o;
        reentrantLock.lock();
        try {
            cjdVar.m = mv2Var;
            cjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                oid oidVar = (oid) ((ehd) obj).k();
                Parcel c = oidVar.c();
                uhd.b(c, (dhd) this.b);
                try {
                    oidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 2:
                mee meeVar = new mee((TaskCompletionSource) obj2, (byte) 0);
                gsf gsfVar = (gsf) ((fnf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(gsfVar.b);
                int i = ewd.a;
                obtain.writeStrongBinder(meeVar);
                obtain.writeInt(1);
                ((a79) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    gsfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 7:
                by5 by5Var = new by5((TaskCompletionSource) obj2, (byte) 0);
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = hwd.a;
                obtain3.writeStrongBinder(by5Var);
                hwd.b(obtain3, (t33) this.b);
                hwd.b(obtain3, ipVar);
                ((tp5) ((vp5) ((ls5) obj).k())).a(obtain3, 6);
                return;
            default:
                s7f s7fVar = new s7f((TaskCompletionSource) obj2, (byte) 2);
                gnd gndVar = (gnd) ((ukf) obj).k();
                Parcel R = gndVar.R();
                awd.d(R, s7fVar);
                R.writeStringArray((String[]) this.b);
                gndVar.W(R, 7);
                return;
        }
    }

    @Override
    public final void b(Object obj) {
        Location location;
        yp5 yp5Var = ((m65) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        yp5Var.onLocationChanged(location);
    }

    @Override
    public final void c(int i) {
        cjd cjdVar = (cjd) this.b;
        ReentrantLock reentrantLock = cjdVar.o;
        reentrantLock.lock();
        try {
            if (cjdVar.n) {
                cjdVar.n = false;
                cjdVar.b.c(i);
                cjdVar.m = null;
                cjdVar.l = null;
            } else {
                cjdVar.n = true;
                cjdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void d(Bundle bundle) {
        cjd cjdVar = (cjd) this.b;
        ReentrantLock reentrantLock = cjdVar.o;
        reentrantLock.lock();
        try {
            cjdVar.m = mv2.f;
            cjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object e() {
        if (cud.b == null) {
            cud.b = new Exception();
        }
        synchronized (cud.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final void f(aia aiaVar, int i) {
        boolean z;
        af1 af1Var = (af1) aiaVar;
        jn8 jn8Var = new jn8(9);
        jn8Var.b = Integer.valueOf(i);
        mo2 mo2Var = (mo2) this.b;
        if (((imd) mo2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        jn8Var.c = Boolean.valueOf(z);
        mo2.L(mo2Var, new nxf(jn8Var));
        mo2Var.N();
    }

    @Override
    public final void g(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            owd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = owd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            owd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            owd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final void h(int i, Object obj, ncf ncfVar) {
        bze bzeVar = (bze) this.b;
        gte gteVar = (gte) obj;
        bzeVar.c(i, 2);
        int c = gteVar.c();
        if (c == -1) {
            c = ncfVar.zzb(gteVar);
            gteVar.b(c);
        }
        bzeVar.g(c);
        ncfVar.e(gteVar, bzeVar.a);
    }

    public final void i(int i, iye iyeVar) {
        bze bzeVar = (bze) this.b;
        bzeVar.c(i, 2);
        bzeVar.g(iyeVar.i());
        bzeVar.k(iyeVar.b, iyeVar.m(), iyeVar.i());
    }

    @Override
    public final void j(aia aiaVar) {
        boolean z;
        af1 af1Var = (af1) aiaVar;
        jn8 jn8Var = new jn8(2);
        mo2 mo2Var = (mo2) this.b;
        if (((imd) mo2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        jn8Var.c = Boolean.valueOf(z);
        mo2.L(mo2Var, new nxf(jn8Var));
        cxf cxfVar = (cxf) mo2Var.e;
        j7f.h(cxfVar);
        cxfVar.a(af1Var);
        af1Var.l = (ajd) mo2Var.f;
    }

    public final void k(int i, Object obj, ncf ncfVar) {
        bze bzeVar = (bze) this.b;
        bzeVar.c(i, 3);
        ncfVar.e((gte) obj, bzeVar.a);
        bzeVar.c(i, 4);
    }

    @Override
    public final void l(aia aiaVar, int i) {
        jn8 jn8Var = new jn8(6);
        jn8Var.b = Integer.valueOf(i);
        nxf nxfVar = new nxf(jn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, nxfVar);
        cxf cxfVar = (cxf) mo2Var.e;
        j7f.h(cxfVar);
        cxfVar.a((af1) aiaVar);
    }

    @Override
    public final void onFailure(Exception exc) {
        qtd qtdVar = (qtd) this.b;
        qtdVar.getClass();
        bl6 bl6Var = qtd.i;
        Log.w(bl6Var.a, bl6Var.d("Fail to store SessionState", new Object[0]), exc);
        qtdVar.b(100);
    }

    @Override
    public final void r(aia aiaVar) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void u(aia aiaVar, boolean z) {
        nxf nxfVar = new nxf(new jn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, nxfVar);
        cxf cxfVar = (cxf) mo2Var.e;
        j7f.h(cxfVar);
        cxfVar.a((af1) aiaVar);
    }

    @Override
    public final void w(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
        jn8 jn8Var = new jn8(8);
        jn8Var.b = Integer.valueOf(i);
        nxf nxfVar = new nxf(jn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, nxfVar);
        mo2Var.N();
    }

    @Override
    public final void y(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
        jn8 jn8Var = new jn8(5);
        jn8Var.b = Integer.valueOf(i);
        nxf nxfVar = new nxf(jn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, nxfVar);
        mo2Var.N();
    }

    public vid(c65 c65Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vid() {
        this.a = (byte) 10;
    }
}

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
public final class mid implements oi9, fhd, OnFailureListener, ne6, u9, eja {
    public final byte a;
    public Object b;

    public mid(rye ryeVar) {
        this.a = (byte) 9;
        Charset charset = m3f.a;
        this.b = ryeVar;
        ryeVar.a = this;
    }

    @Override
    public final void C(xha xhaVar, String str) {
        dxf dxfVar = new dxf(new gn8(7));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, dxfVar);
        swf swfVar = (swf) mo2Var.e;
        z6f.h(swfVar);
        swfVar.a((af1) xhaVar);
        swf swfVar2 = (swf) mo2Var.e;
        z6f.h(swfVar2);
        String str2 = swfVar2.k;
        if (str2 == null) {
            swfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            swfVar2.b(4);
        }
    }

    @Override
    public final void D(xha xhaVar, String str) {
        dxf dxfVar = new dxf(new gn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, dxfVar);
        swf swfVar = (swf) mo2Var.e;
        z6f.h(swfVar);
        swfVar.a((af1) xhaVar);
        swf swfVar2 = (swf) mo2Var.e;
        z6f.h(swfVar2);
        String str2 = swfVar2.k;
        if (str2 == null) {
            swfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            swfVar2.b(4);
        }
    }

    @Override
    public final void a(mv2 mv2Var) {
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            tidVar.m = mv2Var;
            tidVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                fid fidVar = (fid) ((vgd) obj).k();
                Parcel c = fidVar.c();
                lhd.b(c, (ugd) this.b);
                try {
                    fidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 2:
                cee ceeVar = new cee((TaskCompletionSource) obj2, (byte) 0);
                wrf wrfVar = (wrf) ((vmf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(wrfVar.b);
                int i = uvd.a;
                obtain.writeStrongBinder(ceeVar);
                obtain.writeInt(1);
                ((x69) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    wrfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 7:
                zx5 zx5Var = new zx5((TaskCompletionSource) obj2, (byte) 0);
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = xvd.a;
                obtain3.writeStrongBinder(zx5Var);
                xvd.b(obtain3, (t33) this.b);
                xvd.b(obtain3, ipVar);
                ((rp5) ((tp5) ((js5) obj).k())).a(obtain3, 6);
                return;
            default:
                i7f i7fVar = new i7f((TaskCompletionSource) obj2, (byte) 2);
                xmd xmdVar = (xmd) ((kkf) obj).k();
                Parcel R = xmdVar.R();
                qvd.d(R, i7fVar);
                R.writeStringArray((String[]) this.b);
                xmdVar.W(R, 7);
                return;
        }
    }

    @Override
    public final void b(Object obj) {
        Location location;
        wp5 wp5Var = ((k65) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        wp5Var.onLocationChanged(location);
    }

    @Override
    public final void c(int i) {
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            if (tidVar.n) {
                tidVar.n = false;
                tidVar.b.c(i);
                tidVar.m = null;
                tidVar.l = null;
            } else {
                tidVar.n = true;
                tidVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void d(Bundle bundle) {
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            tidVar.m = mv2.f;
            tidVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object e() {
        if (std.b == null) {
            std.b = new Exception();
        }
        synchronized (std.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final void f(xha xhaVar, int i) {
        boolean z;
        af1 af1Var = (af1) xhaVar;
        gn8 gn8Var = new gn8(9);
        gn8Var.b = Integer.valueOf(i);
        mo2 mo2Var = (mo2) this.b;
        if (((zld) mo2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        gn8Var.c = Boolean.valueOf(z);
        mo2.L(mo2Var, new dxf(gn8Var));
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
            ewd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = ewd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            ewd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            ewd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final void h(int i, Object obj, dcf dcfVar) {
        rye ryeVar = (rye) this.b;
        wse wseVar = (wse) obj;
        ryeVar.c(i, 2);
        int c = wseVar.c();
        if (c == -1) {
            c = dcfVar.zzb(wseVar);
            wseVar.b(c);
        }
        ryeVar.g(c);
        dcfVar.e(wseVar, ryeVar.a);
    }

    public final void i(int i, yxe yxeVar) {
        rye ryeVar = (rye) this.b;
        ryeVar.c(i, 2);
        ryeVar.g(yxeVar.i());
        ryeVar.k(yxeVar.b, yxeVar.m(), yxeVar.i());
    }

    @Override
    public final void j(xha xhaVar) {
        boolean z;
        af1 af1Var = (af1) xhaVar;
        gn8 gn8Var = new gn8(2);
        mo2 mo2Var = (mo2) this.b;
        if (((zld) mo2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        gn8Var.c = Boolean.valueOf(z);
        mo2.L(mo2Var, new dxf(gn8Var));
        swf swfVar = (swf) mo2Var.e;
        z6f.h(swfVar);
        swfVar.a(af1Var);
        af1Var.l = (rid) mo2Var.f;
    }

    public final void k(int i, Object obj, dcf dcfVar) {
        rye ryeVar = (rye) this.b;
        ryeVar.c(i, 3);
        dcfVar.e((wse) obj, ryeVar.a);
        ryeVar.c(i, 4);
    }

    @Override
    public final void l(xha xhaVar, int i) {
        gn8 gn8Var = new gn8(6);
        gn8Var.b = Integer.valueOf(i);
        dxf dxfVar = new dxf(gn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, dxfVar);
        swf swfVar = (swf) mo2Var.e;
        z6f.h(swfVar);
        swfVar.a((af1) xhaVar);
    }

    @Override
    public final void onFailure(Exception exc) {
        gtd gtdVar = (gtd) this.b;
        gtdVar.getClass();
        zk6 zk6Var = gtd.i;
        Log.w(zk6Var.a, zk6Var.d("Fail to store SessionState", new Object[0]), exc);
        gtdVar.b(100);
    }

    @Override
    public final void r(xha xhaVar) {
        af1 af1Var = (af1) xhaVar;
    }

    @Override
    public final void u(xha xhaVar, boolean z) {
        dxf dxfVar = new dxf(new gn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, dxfVar);
        swf swfVar = (swf) mo2Var.e;
        z6f.h(swfVar);
        swfVar.a((af1) xhaVar);
    }

    @Override
    public final void w(xha xhaVar, int i) {
        af1 af1Var = (af1) xhaVar;
        gn8 gn8Var = new gn8(8);
        gn8Var.b = Integer.valueOf(i);
        dxf dxfVar = new dxf(gn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, dxfVar);
        mo2Var.N();
    }

    @Override
    public final void y(xha xhaVar, int i) {
        af1 af1Var = (af1) xhaVar;
        gn8 gn8Var = new gn8(5);
        gn8Var.b = Integer.valueOf(i);
        dxf dxfVar = new dxf(gn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, dxfVar);
        mo2Var.N();
    }

    public mid(a65 a65Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mid() {
        this.a = (byte) 10;
    }
}

package defpackage;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class ved implements ie9, OnFailureListener, db6, r9, wea {
    public final byte a;
    public Object b;

    public ved(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    @Override
    public final void C(pda pdaVar) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void E(pda pdaVar, boolean z) {
        bsf bsfVar = new bsf(new bj8(4));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, bsfVar);
        qrf qrfVar = (qrf) dn2Var.e;
        t1f.h(qrfVar);
        qrfVar.a((ae1) pdaVar);
    }

    @Override
    public final void F(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
        bj8 bj8Var = new bj8(8);
        bj8Var.b = Integer.valueOf(i);
        bsf bsfVar = new bsf(bj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, bsfVar);
        dn2Var.N();
    }

    @Override
    public final void L(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
        bj8 bj8Var = new bj8(5);
        bj8Var.b = Integer.valueOf(i);
        bsf bsfVar = new bsf(bj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, bsfVar);
        dn2Var.N();
    }

    @Override
    public final void Q(pda pdaVar, String str) {
        bsf bsfVar = new bsf(new bj8(7));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, bsfVar);
        qrf qrfVar = (qrf) dn2Var.e;
        t1f.h(qrfVar);
        qrfVar.a((ae1) pdaVar);
        qrf qrfVar2 = (qrf) dn2Var.e;
        t1f.h(qrfVar2);
        String str2 = qrfVar2.k;
        if (str2 == null) {
            qrfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            qrfVar2.b(4);
        }
    }

    @Override
    public final void S(pda pdaVar, String str) {
        bsf bsfVar = new bsf(new bj8(4));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, bsfVar);
        qrf qrfVar = (qrf) dn2Var.e;
        t1f.h(qrfVar);
        qrfVar.a((ae1) pdaVar);
        qrf qrfVar2 = (qrf) dn2Var.e;
        t1f.h(qrfVar2);
        String str2 = qrfVar2.k;
        if (str2 == null) {
            qrfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            qrfVar2.b(4);
        }
    }

    @Override
    public final void a(Object obj) {
        Location location;
        pm5 pm5Var = ((g35) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        pm5Var.onLocationChanged(location);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                b9e b9eVar = new b9e((TaskCompletionSource) obj2, (byte) 0);
                umf umfVar = (umf) ((uhf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(umfVar.b);
                int i = tqd.a;
                obtain.writeStrongBinder(b9eVar);
                obtain.writeInt(1);
                ((l29) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    umfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 5:
                su5 su5Var = new su5((TaskCompletionSource) obj2, (byte) 0);
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = wqd.a;
                obtain3.writeStrongBinder(su5Var);
                wqd.b(obtain3, (e23) this.b);
                wqd.b(obtain3, hoVar);
                ((km5) ((mm5) ((bp5) obj).k())).a(obtain3, 6);
                return;
            default:
                i2f i2fVar = new i2f((TaskCompletionSource) obj2, (byte) 2);
                vhd vhdVar = (vhd) ((jff) obj).k();
                Parcel R = vhdVar.R();
                pqd.d(R, i2fVar);
                R.writeStringArray((String[]) this.b);
                vhdVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, Object obj, c7f c7fVar) {
        rte rteVar = (rte) this.b;
        vne vneVar = (vne) obj;
        rteVar.c(i, 2);
        int c = vneVar.c();
        if (c == -1) {
            c = c7fVar.zzb(vneVar);
            vneVar.b(c);
        }
        rteVar.g(c);
        c7fVar.e(vneVar, rteVar.a);
    }

    public final void c(int i, xse xseVar) {
        rte rteVar = (rte) this.b;
        rteVar.c(i, 2);
        rteVar.g(xseVar.i());
        rteVar.k(xseVar.b, xseVar.m(), xseVar.i());
    }

    public final void d(int i, Object obj, c7f c7fVar) {
        rte rteVar = (rte) this.b;
        rteVar.c(i, 3);
        c7fVar.e((vne) obj, rteVar.a);
        rteVar.c(i, 4);
    }

    public final void e(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new efd();
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (entry.getValue() == null) {
                    try {
                        throw null;
                        break;
                    } catch (RemoteException unused) {
                        String valueOf = String.valueOf(entry.getKey());
                        Log.w("WearableClient", "onPostInitHandler: Didn't add: " + valueOf + "/null");
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = q9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            drd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = drd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            drd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            drd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void o(pda pdaVar, int i) {
        boolean z;
        ae1 ae1Var = (ae1) pdaVar;
        bj8 bj8Var = new bj8(9);
        bj8Var.b = Integer.valueOf(i);
        dn2 dn2Var = (dn2) this.b;
        if (((xgd) dn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        bj8Var.c = Boolean.valueOf(z);
        dn2.L(dn2Var, new bsf(bj8Var));
        dn2Var.N();
    }

    @Override
    public final void onFailure(Exception exc) {
        fod fodVar = (fod) this.b;
        fodVar.getClass();
        oh6 oh6Var = fod.i;
        Log.w(oh6Var.a, oh6Var.d("Fail to store SessionState", new Object[0]), exc);
        fodVar.b(100);
    }

    @Override
    public final void q(pda pdaVar) {
        boolean z;
        ae1 ae1Var = (ae1) pdaVar;
        bj8 bj8Var = new bj8(2);
        dn2 dn2Var = (dn2) this.b;
        if (((xgd) dn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        bj8Var.c = Boolean.valueOf(z);
        dn2.L(dn2Var, new bsf(bj8Var));
        qrf qrfVar = (qrf) dn2Var.e;
        t1f.h(qrfVar);
        qrfVar.a(ae1Var);
        ae1Var.l = (ksd) dn2Var.f;
    }

    @Override
    public final void r(pda pdaVar, int i) {
        bj8 bj8Var = new bj8(6);
        bj8Var.b = Integer.valueOf(i);
        bsf bsfVar = new bsf(bj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, bsfVar);
        qrf qrfVar = (qrf) dn2Var.e;
        t1f.h(qrfVar);
        qrfVar.a((ae1) pdaVar);
    }

    public ved(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ved(w25 w25Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ved(rte rteVar) {
        this.a = (byte) 7;
        Charset charset = mye.a;
        this.b = rteVar;
        rteVar.a = this;
    }
}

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
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class hee implements fl6, u9, ir9, ysa {
    public final byte a;
    public Object b;

    public hee(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    @Override
    public final void a(rra rraVar, int i) {
        boolean z;
        rg1 rg1Var = (rg1) rraVar;
        ov8 ov8Var = new ov8(9);
        ov8Var.b = Integer.valueOf(i);
        rq2 rq2Var = (rq2) this.b;
        if (((kzd) rq2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        ov8Var.c = Boolean.valueOf(z);
        rq2.L(rq2Var, new jag(ov8Var));
        rq2Var.N();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 3:
                o46 o46Var = new o46((TaskCompletionSource) obj2, (byte) 0);
                jq jqVar = new jq(new vu2(-1, -1, 0, true), false);
                jqVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = h9e.a;
                obtain.writeStrongBinder(o46Var);
                h9e.b(obtain, (a63) this.b);
                h9e.b(obtain, jqVar);
                ((vv5) ((xv5) ((ny5) obj).k())).a(obtain, 6);
                return;
            default:
                qkf qkfVar = new qkf((TaskCompletionSource) obj2, (byte) 2);
                i0e i0eVar = (i0e) ((sxf) obj).k();
                Parcel R = i0eVar.R();
                a9e.d(R, qkfVar);
                R.writeStringArray((String[]) this.b);
                i0eVar.W(R, 7);
                return;
        }
    }

    @Override
    public final void b(rra rraVar) {
        boolean z;
        rg1 rg1Var = (rg1) rraVar;
        ov8 ov8Var = new ov8(2);
        rq2 rq2Var = (rq2) this.b;
        if (((kzd) rq2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        ov8Var.c = Boolean.valueOf(z);
        rq2.L(rq2Var, new jag(ov8Var));
        y9g y9gVar = (y9g) rq2Var.e;
        zkf.h(y9gVar);
        y9gVar.a(rg1Var);
        rg1Var.l = (jxd) rq2Var.f;
    }

    @Override
    public final void c(Object obj) {
        Location location;
        aw5 aw5Var = ((lc5) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        aw5Var.onLocationChanged(location);
    }

    @Override
    public final void d(rra rraVar, int i) {
        ov8 ov8Var = new ov8(6);
        ov8Var.b = Integer.valueOf(i);
        jag jagVar = new jag(ov8Var);
        rq2 rq2Var = (rq2) this.b;
        rq2.L(rq2Var, jagVar);
        y9g y9gVar = (y9g) rq2Var.e;
        zkf.h(y9gVar);
        y9gVar.a((rg1) rraVar);
    }

    @Override
    public final void e(rra rraVar) {
        rg1 rg1Var = (rg1) rraVar;
    }

    @Override
    public final void f(rra rraVar, boolean z) {
        jag jagVar = new jag(new ov8(4));
        rq2 rq2Var = (rq2) this.b;
        rq2.L(rq2Var, jagVar);
        y9g y9gVar = (y9g) rq2Var.e;
        zkf.h(y9gVar);
        y9gVar.a((rg1) rraVar);
    }

    public final void g(int i, Object obj, kpf kpfVar) {
        zbf zbfVar = (zbf) this.b;
        e6f e6fVar = (e6f) obj;
        zbfVar.c(i, 2);
        int c = e6fVar.c();
        if (c == -1) {
            c = kpfVar.zzb(e6fVar);
            e6fVar.b(c);
        }
        zbfVar.g(c);
        kpfVar.d(e6fVar, zbfVar.a);
    }

    public final void h(int i, gbf gbfVar) {
        zbf zbfVar = (zbf) this.b;
        zbfVar.c(i, 2);
        zbfVar.g(gbfVar.g());
        zbfVar.k(gbfVar.b, gbfVar.m(), gbfVar.g());
    }

    public final void i(int i, Object obj, kpf kpfVar) {
        zbf zbfVar = (zbf) this.b;
        zbfVar.c(i, 3);
        kpfVar.d((e6f) obj, zbfVar.a);
        zbfVar.c(i, 4);
    }

    @Override
    public final void j(rra rraVar, int i) {
        rg1 rg1Var = (rg1) rraVar;
        ov8 ov8Var = new ov8(8);
        ov8Var.b = Integer.valueOf(i);
        jag jagVar = new jag(ov8Var);
        rq2 rq2Var = (rq2) this.b;
        rq2.L(rq2Var, jagVar);
        rq2Var.N();
    }

    @Override
    public final void k(rra rraVar, int i) {
        rg1 rg1Var = (rg1) rraVar;
        ov8 ov8Var = new ov8(5);
        ov8Var.b = Integer.valueOf(i);
        jag jagVar = new jag(ov8Var);
        rq2 rq2Var = (rq2) this.b;
        rq2.L(rq2Var, jagVar);
        rq2Var.N();
    }

    public final void l(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new vxd();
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
    public final void q(Object obj) {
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
            o9e.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = o9e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            o9e.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            o9e.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void w(rra rraVar, String str) {
        jag jagVar = new jag(new ov8(7));
        rq2 rq2Var = (rq2) this.b;
        rq2.L(rq2Var, jagVar);
        y9g y9gVar = (y9g) rq2Var.e;
        zkf.h(y9gVar);
        y9gVar.a((rg1) rraVar);
        y9g y9gVar2 = (y9g) rq2Var.e;
        zkf.h(y9gVar2);
        String str2 = y9gVar2.k;
        if (str2 == null) {
            y9gVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            y9gVar2.b(4);
        }
    }

    @Override
    public final void z(rra rraVar, String str) {
        jag jagVar = new jag(new ov8(4));
        rq2 rq2Var = (rq2) this.b;
        rq2.L(rq2Var, jagVar);
        y9g y9gVar = (y9g) rq2Var.e;
        zkf.h(y9gVar);
        y9gVar.a((rg1) rraVar);
        y9g y9gVar2 = (y9g) rq2Var.e;
        zkf.h(y9gVar2);
        String str2 = y9gVar2.k;
        if (str2 == null) {
            y9gVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            y9gVar2.b(4);
        }
    }

    public hee(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public hee(hj4 hj4Var, String[] strArr) {
        this.a = (byte) 4;
        this.b = strArr;
    }

    public hee(zbf zbfVar) {
        this.a = (byte) 5;
        Charset charset = ugf.a;
        this.b = zbfVar;
        zbfVar.a = this;
    }
}

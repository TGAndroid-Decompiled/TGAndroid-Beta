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
public final class tgf implements cr9, OnFailureListener, zk6, u9, qsa {
    public final byte a;
    public Object b;

    public tgf(fvg fvgVar) {
        this.a = (byte) 6;
        Charset charset = a0h.a;
        this.b = fvgVar;
        fvgVar.a = this;
    }

    @Override
    public final void C(jra jraVar, String str) {
        qth qthVar = new qth(new kv8(7));
        jq2 jq2Var = (jq2) this.b;
        jq2.K(jq2Var, qthVar);
        fth fthVar = (fth) jq2Var.e;
        g4h.h(fthVar);
        fthVar.a((lg1) jraVar);
        fth fthVar2 = (fth) jq2Var.e;
        g4h.h(fthVar2);
        String str2 = fthVar2.k;
        if (str2 == null) {
            fthVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            fthVar2.b(4);
        }
    }

    @Override
    public final void D(jra jraVar, String str) {
        qth qthVar = new qth(new kv8(4));
        jq2 jq2Var = (jq2) this.b;
        jq2.K(jq2Var, qthVar);
        fth fthVar = (fth) jq2Var.e;
        g4h.h(fthVar);
        fthVar.a((lg1) jraVar);
        fth fthVar2 = (fth) jq2Var.e;
        g4h.h(fthVar2);
        String str2 = fthVar2.k;
        if (str2 == null) {
            fthVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            fthVar2.b(4);
        }
    }

    public final void a(int i, Object obj, q8h q8hVar) {
        fvg fvgVar = (fvg) this.b;
        kpg kpgVar = (kpg) obj;
        fvgVar.c(i, 2);
        int c = kpgVar.c();
        if (c == -1) {
            c = q8hVar.zzb(kpgVar);
            kpgVar.b(c);
        }
        fvgVar.g(c);
        q8hVar.e(kpgVar, fvgVar.a);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                rag ragVar = new rag((TaskCompletionSource) obj2, (byte) 0);
                ioh iohVar = (ioh) ((ijh) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(iohVar.b);
                int i = lsf.a;
                obtain.writeStrongBinder(ragVar);
                obtain.writeInt(1);
                ((kf9) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    iohVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 4:
                g46 g46Var = new g46((TaskCompletionSource) obj2, (byte) 0);
                hq hqVar = new hq(new nu2(-1, -1, 0, true), false);
                hqVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = osf.a;
                obtain3.writeStrongBinder(g46Var);
                osf.b(obtain3, (s53) this.b);
                osf.b(obtain3, hqVar);
                ((mv5) ((ov5) ((ey5) obj).k())).a(obtain3, 6);
                return;
            default:
                w3h w3hVar = new w3h((TaskCompletionSource) obj2, (byte) 2);
                pjf pjfVar = (pjf) ((ygh) obj).k();
                Parcel R = pjfVar.R();
                hsf.d(R, w3hVar);
                R.writeStringArray((String[]) this.b);
                pjfVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, mug mugVar) {
        fvg fvgVar = (fvg) this.b;
        fvgVar.c(i, 2);
        fvgVar.g(mugVar.g());
        fvgVar.k(mugVar.b, mugVar.m(), mugVar.g());
    }

    public final void c(int i, Object obj, q8h q8hVar) {
        fvg fvgVar = (fvg) this.b;
        fvgVar.c(i, 3);
        q8hVar.e((kpg) obj, fvgVar.a);
        fvgVar.c(i, 4);
    }

    @Override
    public final void d(jra jraVar, int i) {
        boolean z;
        lg1 lg1Var = (lg1) jraVar;
        kv8 kv8Var = new kv8(9);
        kv8Var.b = Integer.valueOf(i);
        jq2 jq2Var = (jq2) this.b;
        if (((rif) jq2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        kv8Var.c = Boolean.valueOf(z);
        jq2.K(jq2Var, new qth(kv8Var));
        jq2Var.M();
    }

    @Override
    public final void i(Object obj) {
        Location location;
        rv5 rv5Var = ((fc5) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        rv5Var.onLocationChanged(location);
    }

    @Override
    public final void j(Object obj) {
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
            vsf.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = vsf.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            vsf.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            vsf.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void m(jra jraVar) {
        boolean z;
        lg1 lg1Var = (lg1) jraVar;
        kv8 kv8Var = new kv8(2);
        jq2 jq2Var = (jq2) this.b;
        if (((rif) jq2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        kv8Var.c = Boolean.valueOf(z);
        jq2.K(jq2Var, new qth(kv8Var));
        fth fthVar = (fth) jq2Var.e;
        g4h.h(fthVar);
        fthVar.a(lg1Var);
        lg1Var.l = (tee) jq2Var.f;
    }

    @Override
    public final void n(jra jraVar, int i) {
        kv8 kv8Var = new kv8(6);
        kv8Var.b = Integer.valueOf(i);
        qth qthVar = new qth(kv8Var);
        jq2 jq2Var = (jq2) this.b;
        jq2.K(jq2Var, qthVar);
        fth fthVar = (fth) jq2Var.e;
        g4h.h(fthVar);
        fthVar.a((lg1) jraVar);
    }

    @Override
    public final void o(jra jraVar) {
        lg1 lg1Var = (lg1) jraVar;
    }

    @Override
    public final void onFailure(Exception exc) {
        wpf wpfVar = (wpf) this.b;
        wpfVar.getClass();
        lr6 lr6Var = wpf.i;
        Log.w(lr6Var.a, lr6Var.d("Fail to store SessionState", new Object[0]), exc);
        wpfVar.b(100);
    }

    @Override
    public final void r(jra jraVar, boolean z) {
        qth qthVar = new qth(new kv8(4));
        jq2 jq2Var = (jq2) this.b;
        jq2.K(jq2Var, qthVar);
        fth fthVar = (fth) jq2Var.e;
        g4h.h(fthVar);
        fthVar.a((lg1) jraVar);
    }

    @Override
    public final void t(jra jraVar, int i) {
        lg1 lg1Var = (lg1) jraVar;
        kv8 kv8Var = new kv8(8);
        kv8Var.b = Integer.valueOf(i);
        qth qthVar = new qth(kv8Var);
        jq2 jq2Var = (jq2) this.b;
        jq2.K(jq2Var, qthVar);
        jq2Var.M();
    }

    @Override
    public final void y(jra jraVar, int i) {
        lg1 lg1Var = (lg1) jraVar;
        kv8 kv8Var = new kv8(5);
        kv8Var.b = Integer.valueOf(i);
        qth qthVar = new qth(kv8Var);
        jq2 jq2Var = (jq2) this.b;
        jq2.K(jq2Var, qthVar);
        jq2Var.M();
    }

    public tgf(vb5 vb5Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tgf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tgf() {
        this.a = (byte) 7;
    }
}

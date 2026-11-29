package defpackage;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.List;
public final class ptd implements x96, r9, kc9, vca {
    public final byte a;
    public Object b;

    public ptd(lre lreVar) {
        this.a = (byte) 4;
        Charset charset = gwe.a;
        this.b = lreVar;
        lreVar.a = this;
    }

    @Override
    public final void R(Object obj) {
        Location location;
        jl5 jl5Var = ((j25) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        jl5Var.onLocationChanged(location);
    }

    @Override
    public final void a(oba obaVar, int i) {
        boolean z;
        ne1 ne1Var = (ne1) obaVar;
        ah8 ah8Var = new ah8(9);
        ah8Var.b = Integer.valueOf(i);
        hn2 hn2Var = (hn2) this.b;
        if (((red) hn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        ah8Var.c = Boolean.valueOf(z);
        hn2.K(hn2Var, new wpf(ah8Var));
        hn2Var.M();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                nt5 nt5Var = new nt5((TaskCompletionSource) obj2, (byte) 0);
                ip ipVar = new ip(new ir2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = qod.a;
                obtain.writeStrongBinder(nt5Var);
                qod.b(obtain, (g23) this.b);
                qod.b(obtain, ipVar);
                ((el5) ((gl5) ((wn5) obj).k())).a(obtain, 6);
                return;
            default:
                c0f c0fVar = new c0f((TaskCompletionSource) obj2, (byte) 2);
                pfd pfdVar = (pfd) ((edf) obj).k();
                Parcel R = pfdVar.R();
                jod.d(R, c0fVar);
                R.writeStringArray((String[]) this.b);
                pfdVar.W(R, 7);
                return;
        }
    }

    @Override
    public final void b(oba obaVar) {
        boolean z;
        ne1 ne1Var = (ne1) obaVar;
        ah8 ah8Var = new ah8(2);
        hn2 hn2Var = (hn2) this.b;
        if (((red) hn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        ah8Var.c = Boolean.valueOf(z);
        hn2.K(hn2Var, new wpf(ah8Var));
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a(ne1Var);
        ne1Var.l = (u6e) hn2Var.f;
    }

    @Override
    public final void c(Object obj) {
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
            xod.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = xod.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            xod.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            xod.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void d(oba obaVar, int i) {
        ah8 ah8Var = new ah8(6);
        ah8Var.b = Integer.valueOf(i);
        wpf wpfVar = new wpf(ah8Var);
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
    }

    @Override
    public final void e(oba obaVar) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void f(oba obaVar, boolean z) {
        wpf wpfVar = new wpf(new ah8(4));
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
    }

    public final void g(int i, Object obj, x4f x4fVar) {
        lre lreVar = (lre) this.b;
        qle qleVar = (qle) obj;
        lreVar.c(i, 2);
        int c = qleVar.c();
        if (c == -1) {
            c = x4fVar.zzb(qleVar);
            qleVar.b(c);
        }
        lreVar.g(c);
        x4fVar.d(qleVar, lreVar.a);
    }

    public final void h(int i, sqe sqeVar) {
        lre lreVar = (lre) this.b;
        lreVar.c(i, 2);
        lreVar.g(sqeVar.i());
        lreVar.k(sqeVar.b, sqeVar.m(), sqeVar.i());
    }

    public final void i(int i, Object obj, x4f x4fVar) {
        lre lreVar = (lre) this.b;
        lreVar.c(i, 3);
        x4fVar.d((qle) obj, lreVar.a);
        lreVar.c(i, 4);
    }

    @Override
    public final void j(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
        ah8 ah8Var = new ah8(8);
        ah8Var.b = Integer.valueOf(i);
        wpf wpfVar = new wpf(ah8Var);
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        hn2Var.M();
    }

    @Override
    public final void k(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
        ah8 ah8Var = new ah8(5);
        ah8Var.b = Integer.valueOf(i);
        wpf wpfVar = new wpf(ah8Var);
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        hn2Var.M();
    }

    @Override
    public final void p(oba obaVar, String str) {
        wpf wpfVar = new wpf(new ah8(7));
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
        lpf lpfVar2 = (lpf) hn2Var.e;
        hze.h(lpfVar2);
        String str2 = lpfVar2.k;
        if (str2 == null) {
            lpfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            lpfVar2.b(4);
        }
    }

    @Override
    public final void q(oba obaVar, String str) {
        wpf wpfVar = new wpf(new ah8(4));
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
        lpf lpfVar2 = (lpf) hn2Var.e;
        hze.h(lpfVar2);
        String str2 = lpfVar2.k;
        if (str2 == null) {
            lpfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            lpfVar2.b(4);
        }
    }

    public ptd(tb4 tb4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    public ptd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ptd() {
        this.a = (byte) 5;
    }
}

package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class qoa extends v15 {
    public final boolean F;
    public final ie4 G;
    public final Bundle H;
    public final Integer I;

    public qoa(Context context, Looper looper, ie4 ie4Var, Bundle bundle, b25 b25Var, c25 c25Var) {
        super(44, ie4Var, b25Var, c25Var, context, looper);
        this.F = true;
        this.G = ie4Var;
        this.H = bundle;
        this.I = (Integer) ie4Var.h;
    }

    public final void B(fad fadVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = x8b.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            r0f.h(num);
            pcd pcdVar = new pcd(2, account, num.intValue(), googleSignInAccount);
            xbd xbdVar = (xbd) k();
            ccd ccdVar = new ccd(1, pcdVar);
            Parcel c = xbdVar.c();
            kbd.b(c, ccdVar);
            kbd.c(c, fadVar);
            xbdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                fadVar.U(new icd(1, new gt2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof xbd) {
            return (xbd) queryLocalInterface;
        }
        return new k8d(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        ie4 ie4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ie4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ie4Var.a);
        }
        return bundle;
    }

    @Override
    public final int i() {
        return 12451000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override
    public final boolean w() {
        return this.F;
    }
}

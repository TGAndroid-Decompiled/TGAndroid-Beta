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
public final class l3b extends sb5 {
    public final boolean F;
    public final tl4 G;
    public final Bundle H;
    public final Integer I;

    public l3b(Context context, Looper looper, tl4 tl4Var, Bundle bundle, yb5 yb5Var, zb5 zb5Var) {
        super(44, tl4Var, yb5Var, zb5Var, context, looper);
        this.F = true;
        this.G = tl4Var;
        this.H = bundle;
        this.I = (Integer) tl4Var.h;
    }

    public final void B(zcf zcfVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = job.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            g4h.h(num);
            lff lffVar = new lff(2, account, num.intValue(), googleSignInAccount);
            ref refVar = (ref) k();
            wef wefVar = new wef(1, lffVar);
            Parcel c = refVar.c();
            eef.b(c, wefVar);
            eef.c(c, zcfVar);
            refVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                zcfVar.U(new cff(1, new nx2(8, null, null), null));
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
        if (queryLocalInterface instanceof ref) {
            return (ref) queryLocalInterface;
        }
        return new ebf(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        tl4 tl4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) tl4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) tl4Var.a);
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

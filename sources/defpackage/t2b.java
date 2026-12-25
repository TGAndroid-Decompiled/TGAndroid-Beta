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
public final class t2b extends vb5 {
    public final boolean F;
    public final yl4 G;
    public final Bundle H;
    public final Integer I;

    public t2b(Context context, Looper looper, yl4 yl4Var, Bundle bundle, bc5 bc5Var, cc5 cc5Var) {
        super(44, yl4Var, bc5Var, cc5Var, context, looper);
        this.F = true;
        this.G = yl4Var;
        this.H = bundle;
        this.I = (Integer) yl4Var.h;
    }

    public final void B(ksd ksdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = rnb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            rjf.h(num);
            wud wudVar = new wud(2, account, num.intValue(), googleSignInAccount);
            cud cudVar = (cud) k();
            hud hudVar = new hud(1, wudVar);
            Parcel c = cudVar.c();
            ptd.b(c, hudVar);
            ptd.c(c, ksdVar);
            cudVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                ksdVar.U(new nud(1, new tx2(8, null, null), null));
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
        if (queryLocalInterface instanceof cud) {
            return (cud) queryLocalInterface;
        }
        return new pqd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        yl4 yl4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) yl4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) yl4Var.a);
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

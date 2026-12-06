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
public final class hsa extends c45 {
    public final boolean F;
    public final ng4 G;
    public final Bundle H;
    public final Integer I;

    public hsa(Context context, Looper looper, ng4 ng4Var, Bundle bundle, j45 j45Var, k45 k45Var) {
        super(44, ng4Var, j45Var, k45Var, context, looper);
        this.F = true;
        this.G = ng4Var;
        this.H = bundle;
        this.I = (Integer) ng4Var.h;
    }

    public final void B(ced cedVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = qcb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            r4f.h(num);
            mgd mgdVar = new mgd(2, account, num.intValue(), googleSignInAccount);
            ufd ufdVar = (ufd) k();
            zfd zfdVar = new zfd(1, mgdVar);
            Parcel c = ufdVar.c();
            hfd.b(c, zfdVar);
            hfd.c(c, cedVar);
            ufdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                cedVar.U(new fgd(1, new wu2(8, null, null), null));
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
        if (queryLocalInterface instanceof ufd) {
            return (ufd) queryLocalInterface;
        }
        return new hcd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        ng4 ng4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ng4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ng4Var.a);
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

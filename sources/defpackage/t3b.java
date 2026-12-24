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
public final class t3b extends yb5 {
    public final boolean F;
    public final am4 G;
    public final Bundle H;
    public final Integer I;

    public t3b(Context context, Looper looper, am4 am4Var, Bundle bundle, ec5 ec5Var, fc5 fc5Var) {
        super(44, am4Var, ec5Var, fc5Var, context, looper);
        this.F = true;
        this.G = am4Var;
        this.H = bundle;
        this.I = (Integer) am4Var.h;
    }

    public final void B(ttd ttdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = qob.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            zkf.h(num);
            fwd fwdVar = new fwd(2, account, num.intValue(), googleSignInAccount);
            lvd lvdVar = (lvd) k();
            qvd qvdVar = new qvd(1, fwdVar);
            Parcel c = lvdVar.c();
            yud.b(c, qvdVar);
            yud.c(c, ttdVar);
            lvdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                ttdVar.U(new wvd(1, new vx2(8, null, null), null));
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
        if (queryLocalInterface instanceof lvd) {
            return (lvd) queryLocalInterface;
        }
        return new yrd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        am4 am4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) am4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) am4Var.a);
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

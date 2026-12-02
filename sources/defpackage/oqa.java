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
public final class oqa extends n35 {
    public final boolean F;
    public final zf4 G;
    public final Bundle H;
    public final Integer I;

    public oqa(Context context, Looper looper, zf4 zf4Var, Bundle bundle, u35 u35Var, v35 v35Var) {
        super(44, zf4Var, u35Var, v35Var, context, looper);
        this.F = true;
        this.G = zf4Var;
        this.H = bundle;
        this.I = (Integer) zf4Var.h;
    }

    public final void B(icd icdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = vab.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            v2f.h(num);
            sed sedVar = new sed(2, account, num.intValue(), googleSignInAccount);
            aed aedVar = (aed) k();
            fed fedVar = new fed(1, sedVar);
            Parcel c = aedVar.c();
            ndd.b(c, fedVar);
            ndd.c(c, icdVar);
            aedVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                icdVar.U(new led(1, new ru2(8, null, null), null));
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
        if (queryLocalInterface instanceof aed) {
            return (aed) queryLocalInterface;
        }
        return new nad(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        zf4 zf4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) zf4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) zf4Var.a);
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

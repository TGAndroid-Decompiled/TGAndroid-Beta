package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
public final class a45 extends c4 {
    public static final Parcelable.Creator<a45> CREATOR = new cqf((byte) 1);
    public static final Scope[] I = new Scope[0];
    public static final lf4[] J = new lf4[0];
    public final String H;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public lf4[] r;
    public lf4[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public a45(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, lf4[] lf4VarArr, lf4[] lf4VarArr2, boolean z, int i4, boolean z2, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        lf4[] lf4VarArr3;
        Account account2;
        IInterface kpdVar;
        if (scopeArr == null) {
            scopeArr2 = I;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        lf4[] lf4VarArr4 = J;
        if (lf4VarArr == null) {
            lf4VarArr3 = lf4VarArr4;
        } else {
            lf4VarArr3 = lf4VarArr;
        }
        lf4VarArr4 = lf4VarArr2 != null ? lf4VarArr2 : lf4VarArr4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = f5.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof au5) {
                    kpdVar = (au5) queryLocalInterface;
                } else {
                    kpdVar = new kpd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                }
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        k4g k4gVar = (k4g) kpdVar;
                        Parcel P = k4gVar.P(k4gVar.R(), 2);
                        Account account3 = (Account) o6e.a(P, Account.CREATOR);
                        P.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.e = iBinder;
            account2 = account;
        }
        this.n = account2;
        this.f = scopeArr2;
        this.h = bundle2;
        this.r = lf4VarArr3;
        this.s = lf4VarArr4;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.H = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        cqf.a(this, parcel, i);
    }
}

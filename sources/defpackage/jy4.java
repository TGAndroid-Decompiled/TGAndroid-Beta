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
public final class jy4 extends e4 {
    public static final Parcelable.Creator<jy4> CREATOR = new kdi((byte) 1);
    public static final Scope[] I = new Scope[0];
    public static final sa4[] J = new sa4[0];
    public final String H;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public sa4[] r;
    public sa4[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public jy4(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, sa4[] sa4VarArr, sa4[] sa4VarArr2, boolean z, int i4, boolean z2, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        sa4[] sa4VarArr3;
        Account account2;
        IInterface ycgVar;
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
        sa4[] sa4VarArr4 = J;
        if (sa4VarArr == null) {
            sa4VarArr3 = sa4VarArr4;
        } else {
            sa4VarArr3 = sa4VarArr;
        }
        sa4VarArr4 = sa4VarArr2 != null ? sa4VarArr2 : sa4VarArr4;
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
                int i5 = h5.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof fm5) {
                    ycgVar = (fm5) queryLocalInterface;
                } else {
                    ycgVar = new ycg(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                }
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        pri priVar = (pri) ycgVar;
                        Parcel P = priVar.P(priVar.R(), 2);
                        Account account3 = (Account) bug.a(P, Account.CREATOR);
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
        this.r = sa4VarArr3;
        this.s = sa4VarArr4;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.H = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        kdi.a(this, parcel, i);
    }
}

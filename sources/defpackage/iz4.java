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
public final class iz4 extends c4 {
    public static final Parcelable.Creator<iz4> CREATOR = new ydf((byte) 1);
    public static final Scope[] F = new Scope[0];
    public static final ib4[] G = new ib4[0];
    public final String E;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public ib4[] r;
    public ib4[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public iz4(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, ib4[] ib4VarArr, ib4[] ib4VarArr2, boolean z, int i4, boolean z2, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        ib4[] ib4VarArr3;
        Account account2;
        IInterface addVar;
        if (scopeArr == null) {
            scopeArr2 = F;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        ib4[] ib4VarArr4 = G;
        if (ib4VarArr == null) {
            ib4VarArr3 = ib4VarArr4;
        } else {
            ib4VarArr3 = ib4VarArr;
        }
        ib4VarArr4 = ib4VarArr2 != null ? ib4VarArr2 : ib4VarArr4;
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
                if (queryLocalInterface instanceof jo5) {
                    addVar = (jo5) queryLocalInterface;
                } else {
                    addVar = new add(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                }
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        fsf fsfVar = (fsf) addVar;
                        Parcel P = fsfVar.P(fsfVar.R(), 2);
                        Account account3 = (Account) iud.a(P, Account.CREATOR);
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
        this.r = ib4VarArr3;
        this.s = ib4VarArr4;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.E = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        ydf.a(this, parcel, i);
    }
}

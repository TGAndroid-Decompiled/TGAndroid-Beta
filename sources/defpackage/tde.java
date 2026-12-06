package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class tde extends mh0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public tde(afd afdVar, byte[] bArr, String str) {
        super(uz9.a, afdVar);
        this.r = bArr;
        this.s = str;
        this.t = new hmf(this);
    }

    @Override
    public final void a(kl9 kl9Var) {
        switch (this.q) {
            case 0:
                a(kl9Var);
                return;
            default:
                a(kl9Var);
                return;
        }
    }

    @Override
    public final kl9 d(Status status) {
        switch (this.q) {
            case 0:
                return new pfe(status, -1);
            default:
                return new lkf(status, null);
        }
    }

    @Override
    public final void n(c45 c45Var) {
        Parcel obtain;
        Parcel obtain2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.q;
        String str = this.s;
        byte[] bArr = this.r;
        Object obj = this.t;
        switch (b) {
            case 0:
                oce oceVar = (oce) ((lxe) c45Var).k();
                ?? bidVar = new bid();
                bidVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(oceVar.c);
                int i = fud.a;
                obtain.writeStrongBinder(bidVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    oceVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                sjd sjdVar = (sjd) c45Var;
                hmf hmfVar = (hmf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = sjdVar.F;
                    str = "";
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null) {
                            String str2 = (String) bundle.get("com.google.android.safetynet.ATTEST_API_KEY");
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                jpe jpeVar = (jpe) sjdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = dud.a;
                if (hmfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(hmfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    jpeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public tde(afd afdVar, String str, String str2, byte[] bArr) {
        super(a5d.a, afdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

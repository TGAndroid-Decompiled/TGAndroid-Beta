package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class hge extends th0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public hge(nhd nhdVar, byte[] bArr, String str) {
        super(p1a.a, nhdVar);
        this.r = bArr;
        this.s = str;
        this.t = new uof(this);
    }

    @Override
    public final void a(dn9 dn9Var) {
        switch (this.q) {
            case 0:
                a(dn9Var);
                return;
            default:
                a(dn9Var);
                return;
        }
    }

    @Override
    public final dn9 d(Status status) {
        switch (this.q) {
            case 0:
                return new die(status, -1);
            default:
                return new ymf(status, null);
        }
    }

    @Override
    public final void n(y55 y55Var) {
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
                cfe cfeVar = (cfe) ((zze) y55Var).k();
                ?? pkdVar = new pkd();
                pkdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(cfeVar.c);
                int i = swd.a;
                obtain.writeStrongBinder(pkdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    cfeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                gmd gmdVar = (gmd) y55Var;
                uof uofVar = (uof) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = gmdVar.F;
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
                xre xreVar = (xre) gmdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = qwd.a;
                if (uofVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(uofVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    xreVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public hge(nhd nhdVar, String str, String str2, byte[] bArr) {
        super(p7d.a, nhdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

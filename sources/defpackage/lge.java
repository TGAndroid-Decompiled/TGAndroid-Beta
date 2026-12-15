package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class lge extends th0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public lge(rhd rhdVar, byte[] bArr, String str) {
        super(s1a.a, rhdVar);
        this.r = bArr;
        this.s = str;
        this.t = new yof(this);
    }

    @Override
    public final void a(gn9 gn9Var) {
        switch (this.q) {
            case 0:
                a(gn9Var);
                return;
            default:
                a(gn9Var);
                return;
        }
    }

    @Override
    public final gn9 d(Status status) {
        switch (this.q) {
            case 0:
                return new hie(status, -1);
            default:
                return new cnf(status, null);
        }
    }

    @Override
    public final void n(b65 b65Var) {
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
                gfe gfeVar = (gfe) ((d0f) b65Var).k();
                ?? tkdVar = new tkd();
                tkdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(gfeVar.c);
                int i = wwd.a;
                obtain.writeStrongBinder(tkdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    gfeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                kmd kmdVar = (kmd) b65Var;
                yof yofVar = (yof) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = kmdVar.F;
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
                bse bseVar = (bse) kmdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = uwd.a;
                if (yofVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(yofVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    bseVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public lge(rhd rhdVar, String str, String str2, byte[] bArr) {
        super(t7d.a, rhdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

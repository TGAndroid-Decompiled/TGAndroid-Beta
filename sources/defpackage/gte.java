package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class gte extends fj0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public gte(rud rudVar, byte[] bArr, String str) {
        super(saa.a, rudVar);
        this.r = bArr;
        this.s = str;
        this.t = new r1g(this);
    }

    @Override
    public final void a(vv9 vv9Var) {
        switch (this.q) {
            case 0:
                a(vv9Var);
                return;
            default:
                a(vv9Var);
                return;
        }
    }

    @Override
    public final vv9 d(Status status) {
        switch (this.q) {
            case 0:
                return new cve(status, -1);
            default:
                return new vzf(status, null);
        }
    }

    @Override
    public final void n(yb5 yb5Var) {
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
                bse bseVar = (bse) ((xcf) yb5Var).k();
                ?? vxdVar = new vxd();
                vxdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(bseVar.c);
                int i = s9e.a;
                obtain.writeStrongBinder(vxdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    bseVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                izd izdVar = (izd) yb5Var;
                r1g r1gVar = (r1g) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = izdVar.F;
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
                v4f v4fVar = (v4f) izdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = q9e.a;
                if (r1gVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(r1gVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    v4fVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public gte(rud rudVar, String str, String str2, byte[] bArr) {
        super(okd.a, rudVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class ceh extends di0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public ceh(rfg rfgVar, byte[] bArr, String str) {
        super(qw9.a, rfgVar);
        this.r = bArr;
        this.s = str;
        this.t = new kmi(this);
    }

    @Override
    public final void a(qi9 qi9Var) {
        switch (this.q) {
            case 0:
                a(qi9Var);
                return;
            default:
                a(qi9Var);
                return;
        }
    }

    @Override
    public final qi9 d(Status status) {
        switch (this.q) {
            case 0:
                return new yfh(status, -1);
            default:
                return new pki(status, null);
        }
    }

    @Override
    public final void n(w45 w45Var) {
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
                xch xchVar = (xch) ((sxh) w45Var).k();
                ?? sigVar = new sig();
                sigVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(xchVar.c);
                int i = qug.a;
                obtain.writeStrongBinder(sigVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    xchVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                fkg fkgVar = (fkg) w45Var;
                kmi kmiVar = (kmi) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = fkgVar.F;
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
                qph qphVar = (qph) fkgVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = oug.a;
                if (kmiVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(kmiVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    qphVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public ceh(rfg rfgVar, String str, String str2, byte[] bArr) {
        super(v5g.a, rfgVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

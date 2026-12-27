package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class mcg extends cj0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public mcg(xdf xdfVar, byte[] bArr, String str) {
        super(kaa.a, xdfVar);
        this.r = bArr;
        this.s = str;
        this.t = new xkh(this);
    }

    @Override
    public final void a(qv9 qv9Var) {
        switch (this.q) {
            case 0:
                a(qv9Var);
                return;
            default:
                a(qv9Var);
                return;
        }
    }

    @Override
    public final qv9 d(Status status) {
        switch (this.q) {
            case 0:
                return new ieg(status, -1);
            default:
                return new bjh(status, null);
        }
    }

    @Override
    public final void n(sb5 sb5Var) {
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
                hbg hbgVar = (hbg) ((dwg) sb5Var).k();
                ?? chfVar = new chf();
                chfVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(hbgVar.c);
                int i = zsf.a;
                obtain.writeStrongBinder(chfVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    hbgVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                pif pifVar = (pif) sb5Var;
                xkh xkhVar = (xkh) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = pifVar.F;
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
                bog bogVar = (bog) pifVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = xsf.a;
                if (xkhVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(xkhVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    bogVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public mcg(xdf xdfVar, String str, String str2, byte[] bArr) {
        super(v3f.a, xdfVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

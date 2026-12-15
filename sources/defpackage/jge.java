package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class jge extends th0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public jge(phd phdVar, byte[] bArr, String str) {
        super(q1a.a, phdVar);
        this.r = bArr;
        this.s = str;
        this.t = new wof(this);
    }

    @Override
    public final void a(en9 en9Var) {
        switch (this.q) {
            case 0:
                a(en9Var);
                return;
            default:
                a(en9Var);
                return;
        }
    }

    @Override
    public final en9 d(Status status) {
        switch (this.q) {
            case 0:
                return new fie(status, -1);
            default:
                return new anf(status, null);
        }
    }

    @Override
    public final void n(z55 z55Var) {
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
                efe efeVar = (efe) ((b0f) z55Var).k();
                ?? rkdVar = new rkd();
                rkdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(efeVar.c);
                int i = uwd.a;
                obtain.writeStrongBinder(rkdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    efeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                imd imdVar = (imd) z55Var;
                wof wofVar = (wof) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = imdVar.F;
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
                zre zreVar = (zre) imdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = swd.a;
                if (wofVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(wofVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    zreVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public jge(phd phdVar, String str, String str2, byte[] bArr) {
        super(r7d.a, phdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

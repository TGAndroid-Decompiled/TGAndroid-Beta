package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class u2h extends ji0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public u2h(h4g h4gVar, byte[] bArr, String str) {
        super(v0a.a, h4gVar);
        this.r = bArr;
        this.s = str;
        this.t = new fbi(this);
    }

    @Override
    public final void a(km9 km9Var) {
        switch (this.q) {
            case 0:
                a(km9Var);
                return;
            default:
                a(km9Var);
                return;
        }
    }

    @Override
    public final km9 d(Status status) {
        switch (this.q) {
            case 0:
                return new q4h(status, -1);
            default:
                return new j9i(status, null);
        }
    }

    @Override
    public final void n(p75 p75Var) {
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
                p1h p1hVar = (p1h) ((kmh) p75Var).k();
                ?? i7gVar = new i7g();
                i7gVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(p1hVar.c);
                int i = hjg.a;
                obtain.writeStrongBinder(i7gVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    p1hVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                w8g w8gVar = (w8g) p75Var;
                fbi fbiVar = (fbi) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = w8gVar.F;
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
                ieh iehVar = (ieh) w8gVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = fjg.a;
                if (fbiVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(fbiVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    iehVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public u2h(h4g h4gVar, String str, String str2, byte[] bArr) {
        super(fuf.a, h4gVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class rqe extends fi0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public rqe(esd esdVar, byte[] bArr, String str) {
        super(e9a.a, esdVar);
        this.r = bArr;
        this.s = str;
        this.t = new ezf(this);
    }

    @Override
    public final void a(eu9 eu9Var) {
        switch (this.q) {
            case 0:
                a(eu9Var);
                return;
            default:
                a(eu9Var);
                return;
        }
    }

    @Override
    public final eu9 d(Status status) {
        switch (this.q) {
            case 0:
                return new nse(status, -1);
            default:
                return new ixf(status, null);
        }
    }

    @Override
    public final void n(oa5 oa5Var) {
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
                mpe mpeVar = (mpe) ((kaf) oa5Var).k();
                ?? hvdVar = new hvd();
                hvdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(mpeVar.c);
                int i = d7e.a;
                obtain.writeStrongBinder(hvdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    mpeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                uwd uwdVar = (uwd) oa5Var;
                ezf ezfVar = (ezf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = uwdVar.F;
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
                h2f h2fVar = (h2f) uwdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = b7e.a;
                if (ezfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(ezfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    h2fVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public rqe(esd esdVar, String str, String str2, byte[] bArr) {
        super(aid.a, esdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class r8e extends kh0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public r8e(x9d x9dVar, byte[] bArr, String str) {
        super(lv9.a, x9dVar);
        this.r = bArr;
        this.s = str;
        this.t = new ehf(this);
    }

    @Override
    public final void a(ch9 ch9Var) {
        switch (this.q) {
            case 0:
                a(ch9Var);
                return;
            default:
                a(ch9Var);
                return;
        }
    }

    @Override
    public final ch9 d(Status status) {
        switch (this.q) {
            case 0:
                return new nae(status, -1);
            default:
                return new iff(status, null);
        }
    }

    @Override
    public final void n(w15 w15Var) {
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
                m7e m7eVar = (m7e) ((jse) w15Var).k();
                ?? ycdVar = new ycd();
                ycdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(m7eVar.c);
                int i = bpd.a;
                obtain.writeStrongBinder(ycdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    m7eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                ped pedVar = (ped) w15Var;
                ehf ehfVar = (ehf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = pedVar.F;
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
                hke hkeVar = (hke) pedVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = zod.a;
                if (ehfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(ehfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    hkeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public r8e(x9d x9dVar, String str, String str2, byte[] bArr) {
        super(vzc.a, x9dVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

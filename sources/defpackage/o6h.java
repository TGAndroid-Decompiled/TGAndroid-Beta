package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class o6h extends ji0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public o6h(b8g b8gVar, byte[] bArr, String str) {
        super(o2a.a, b8gVar);
        this.r = bArr;
        this.s = str;
        this.t = new yei(this);
    }

    @Override
    public final void a(do9 do9Var) {
        switch (this.q) {
            case 0:
                a(do9Var);
                return;
            default:
                a(do9Var);
                return;
        }
    }

    @Override
    public final do9 d(Status status) {
        switch (this.q) {
            case 0:
                return new k8h(status, -1);
            default:
                return new cdi(status, null);
        }
    }

    @Override
    public final void n(q75 q75Var) {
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
                j5h j5hVar = (j5h) ((eqh) q75Var).k();
                ?? cbgVar = new cbg();
                cbgVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(j5hVar.c);
                int i = bng.a;
                obtain.writeStrongBinder(cbgVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    j5hVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                qcg qcgVar = (qcg) q75Var;
                yei yeiVar = (yei) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = qcgVar.F;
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
                cih cihVar = (cih) qcgVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = zmg.a;
                if (yeiVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(yeiVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    cihVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public o6h(b8g b8gVar, String str, String str2, byte[] bArr) {
        super(cyf.a, b8gVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}

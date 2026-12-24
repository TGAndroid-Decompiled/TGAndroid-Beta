package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;
public final class lwd extends xrd {
    public final byte b = 1;
    public final Object c;

    public lwd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (uqf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(rl4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        boolean z;
        BasePendingResult basePendingResult;
        String e;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                twd.b(parcel);
                nof.a((Status) twd.a(parcel, Status.CREATOR), (ek0) twd.a(parcel, ek0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    fxd.A1(revocationBoundService).B1();
                } else {
                    T();
                    qob a = qob.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(qob.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    hj4 a2 = ocf.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        rud rudVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        exd.a.a("Revoking access", new Object[0]);
                        String e3 = qob.a(context).e("refreshToken");
                        exd.b(context);
                        if (z) {
                            if (e3 == null) {
                                hk0 hk0Var = qwd.c;
                                Status status = new Status(4, null, null, null);
                                zkf.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new gvd(status);
                                basePendingResult.a(status);
                            } else {
                                qwd qwdVar = new qwd(e3);
                                new Thread(qwdVar).start();
                                basePendingResult = qwdVar.b;
                            }
                        } else {
                            cxd cxdVar = new cxd(rudVar, (byte) 1);
                            rudVar.b.d(1, cxdVar);
                            basePendingResult = cxdVar;
                        }
                        u4e.a(basePendingResult, new Object());
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public lwd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

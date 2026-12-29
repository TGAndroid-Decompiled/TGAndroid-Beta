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
public final class u9g extends h5g {
    public final byte b = 1;
    public final Object c;

    public u9g(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (w4i.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(sh4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                cag.b(parcel);
                o3i.a((Status) cag.a(parcel, Status.CREATOR), (ij0) cag.a(parcel, ij0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    oag.u1(revocationBoundService).v1();
                } else {
                    T();
                    teb a = teb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(teb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    if4 a2 = nqh.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        b8g b8gVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nag.a.a("Revoking access", new Object[0]);
                        String e3 = teb.a(context).e("refreshToken");
                        nag.b(context);
                        if (z) {
                            if (e3 == null) {
                                lj0 lj0Var = z9g.c;
                                Status status = new Status(4, null, null, null);
                                ryh.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new q8g(status);
                                basePendingResult.a(status);
                            } else {
                                z9g z9gVar = new z9g(e3);
                                new Thread(z9gVar).start();
                                basePendingResult = z9gVar.b;
                            }
                        } else {
                            lag lagVar = new lag(b8gVar, (byte) 1);
                            b8gVar.b.d(1, lagVar);
                            basePendingResult = lagVar;
                        }
                        iig.a(basePendingResult, new Object());
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public u9g(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

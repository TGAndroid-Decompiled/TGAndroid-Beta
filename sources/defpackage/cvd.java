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
public final class cvd extends oqd {
    public final byte b = 1;
    public final Object c;

    public cvd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (mpf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(pl4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                kvd.b(parcel);
                fnf.a((Status) kvd.a(parcel, Status.CREATOR), (ek0) kvd.a(parcel, ek0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    wvd.z1(revocationBoundService).A1();
                } else {
                    T();
                    rnb a = rnb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(rnb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    fj4 a2 = jbf.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        itd itdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vvd.a.a("Revoking access", new Object[0]);
                        String e3 = rnb.a(context).e("refreshToken");
                        vvd.b(context);
                        if (z) {
                            if (e3 == null) {
                                hk0 hk0Var = hvd.c;
                                Status status = new Status(4, null, null, null);
                                rjf.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new xtd(status);
                                basePendingResult.a(status);
                            } else {
                                hvd hvdVar = new hvd(e3);
                                new Thread(hvdVar).start();
                                basePendingResult = hvdVar.b;
                            }
                        } else {
                            tvd tvdVar = new tvd(itdVar, (byte) 1);
                            itdVar.b.d(1, tvdVar);
                            basePendingResult = tvdVar;
                        }
                        q3e.a(basePendingResult, new Object());
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public cvd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

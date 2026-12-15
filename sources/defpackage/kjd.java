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
public final class kjd extends xed {
    public final byte b = 1;
    public final Object c;

    public kjd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (odf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(jo4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                sjd.b(parcel);
                hbf.a((Status) sjd.a(parcel, Status.CREATOR), (si0) sjd.a(parcel, si0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    ekd.P2(revocationBoundService).Q2();
                } else {
                    T();
                    bfb a = bfb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(bfb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    qe4 a2 = lze.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        rhd rhdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dkd.a.a("Revoking access", new Object[0]);
                        String e3 = bfb.a(context).e("refreshToken");
                        dkd.b(context);
                        if (z) {
                            if (e3 == null) {
                                vi0 vi0Var = pjd.c;
                                Status status = new Status(4, null, null, null);
                                n7f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new gid(status);
                                basePendingResult.a(status);
                            } else {
                                pjd pjdVar = new pjd(e3);
                                new Thread(pjdVar).start();
                                basePendingResult = pjdVar.b;
                            }
                        } else {
                            bkd bkdVar = new bkd(rhdVar, (byte) 1);
                            rhdVar.b.d(1, bkdVar);
                            basePendingResult = bkdVar;
                        }
                        yrd.a(basePendingResult, new ytf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public kjd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

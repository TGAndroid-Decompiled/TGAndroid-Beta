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
public final class sgd extends gcd {
    public final byte b = 1;
    public final Object c;

    public sgd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (taf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(xg4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                ahd.b(parcel);
                n8f.a((Status) ahd.a(parcel, Status.CREATOR), (mi0) ahd.a(parcel, mi0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    mhd.M(revocationBoundService).N();
                } else {
                    T();
                    qcb a = qcb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(qcb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    wd4 a2 = mwe.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        afd afdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lhd.a.a("Revoking access", new Object[0]);
                        String e3 = qcb.a(context).e("refreshToken");
                        lhd.b(context);
                        if (z) {
                            if (e3 == null) {
                                pi0 pi0Var = xgd.c;
                                Status status = new Status(4, null, null, null);
                                r4f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new pfd(status);
                                basePendingResult.a(status);
                            } else {
                                xgd xgdVar = new xgd(e3);
                                new Thread(xgdVar).start();
                                basePendingResult = xgdVar.b;
                            }
                        } else {
                            jhd jhdVar = new jhd(afdVar, (byte) 1);
                            afdVar.b.d(1, jhdVar);
                            basePendingResult = jhdVar;
                        }
                        gpd.a(basePendingResult, new grf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public sgd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

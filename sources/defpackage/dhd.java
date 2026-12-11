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
public final class dhd extends scd {
    public final byte b = 1;
    public final Object c;

    public dhd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (fbf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(ah4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                lhd.b(parcel);
                z8f.a((Status) lhd.a(parcel, Status.CREATOR), (si0) lhd.a(parcel, si0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    xhd.Z0(revocationBoundService).a1();
                } else {
                    T();
                    idb a = idb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(idb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    zd4 a2 = dxe.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        mfd mfdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        whd.a.a("Revoking access", new Object[0]);
                        String e3 = idb.a(context).e("refreshToken");
                        whd.b(context);
                        if (z) {
                            if (e3 == null) {
                                vi0 vi0Var = ihd.c;
                                Status status = new Status(4, null, null, null);
                                f5f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new bgd(status);
                                basePendingResult.a(status);
                            } else {
                                ihd ihdVar = new ihd(e3);
                                new Thread(ihdVar).start();
                                basePendingResult = ihdVar.b;
                            }
                        } else {
                            uhd uhdVar = new uhd(mfdVar, (byte) 1);
                            mfdVar.b.d(1, uhdVar);
                            basePendingResult = uhdVar;
                        }
                        spd.a(basePendingResult, new rrf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public dhd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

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
public final class udd extends j9d {
    public final byte b = 1;
    public final Object c;

    public udd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (r7f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(nf4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                ced.b(parcel);
                n5f.a((Status) ced.a(parcel, Status.CREATOR), (th0) ced.a(parcel, th0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    oed.c1(revocationBoundService).d1();
                } else {
                    T();
                    y9b a = y9b.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(y9b.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    nc4 a2 = pte.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        dcd dcdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ned.a.a("Revoking access", new Object[0]);
                        String e3 = y9b.a(context).e("refreshToken");
                        ned.b(context);
                        if (z) {
                            if (e3 == null) {
                                wh0 wh0Var = zdd.c;
                                Status status = new Status(4, null, null, null);
                                t1f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new scd(status);
                                basePendingResult.a(status);
                            } else {
                                zdd zddVar = new zdd(e3);
                                new Thread(zddVar).start();
                                basePendingResult = zddVar.b;
                            }
                        } else {
                            led ledVar = new led(dcdVar, (byte) 1);
                            dcdVar.b.d(1, ledVar);
                            basePendingResult = ledVar;
                        }
                        imd.a(basePendingResult, new iof((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public udd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

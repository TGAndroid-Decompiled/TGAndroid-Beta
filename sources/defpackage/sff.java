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
public final class sff extends dbf {
    public final byte b = 1;
    public final Object c;

    public sff(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (hah.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(kl4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                agf.b(parcel);
                t8h.a((Status) agf.a(parcel, Status.CREATOR), (bk0) agf.a(parcel, bk0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    mgf.e1(revocationBoundService).n1();
                } else {
                    T();
                    job a = job.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(job.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    aj4 a2 = yvg.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        xdf xdfVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lgf.a.a("Revoking access", new Object[0]);
                        String e3 = job.a(context).e("refreshToken");
                        lgf.b(context);
                        if (z) {
                            if (e3 == null) {
                                ek0 ek0Var = xff.c;
                                Status status = new Status(4, null, null, null);
                                g4h.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new mef(status);
                                basePendingResult.a(status);
                            } else {
                                xff xffVar = new xff(e3);
                                new Thread(xffVar).start();
                                basePendingResult = xffVar.b;
                            }
                        } else {
                            jgf jgfVar = new jgf(xdfVar, (byte) 1);
                            xdfVar.b.d(1, jgfVar);
                            basePendingResult = jgfVar;
                        }
                        gof.a(basePendingResult, new Object());
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public sff(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

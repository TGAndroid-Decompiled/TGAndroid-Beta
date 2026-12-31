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
public final class jhg extends xcg {
    public final byte b = 1;
    public final Object c;

    public jhg(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (aei.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(of4.q(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                rhg.b(parcel);
                jci.a((Status) rhg.a(parcel, Status.CREATOR), (cj0) rhg.a(parcel, cj0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    dig.r2(revocationBoundService).s2();
                } else {
                    T();
                    q7b a = q7b.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(q7b.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    fd4 a2 = ryh.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        rfg rfgVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cig.a.a("Revoking access", new Object[0]);
                        String e3 = q7b.a(context).e("refreshToken");
                        cig.b(context);
                        if (z) {
                            if (e3 == null) {
                                fj0 fj0Var = ohg.c;
                                Status status = new Status(4, null, null, null);
                                z6i.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new hgg(status);
                                basePendingResult.a(status);
                            } else {
                                ohg ohgVar = new ohg(e3);
                                new Thread(ohgVar).start();
                                basePendingResult = ohgVar.b;
                            }
                        } else {
                            aig aigVar = new aig(rfgVar, (byte) 1);
                            rfgVar.b.d(1, aigVar);
                            basePendingResult = aigVar;
                        }
                        zpg.a(basePendingResult, new Object());
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public jhg(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

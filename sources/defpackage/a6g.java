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
public final class a6g extends n1g {
    public final byte b = 1;
    public final Object c;

    public a6g(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (e1i.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(rh4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                i6g.b(parcel);
                wzh.a((Status) i6g.a(parcel, Status.CREATOR), (ij0) i6g.a(parcel, ij0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    u6g.q1(revocationBoundService).u1();
                } else {
                    T();
                    adb a = adb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(adb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    hf4 a2 = umh.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        h4g h4gVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        t6g.a.a("Revoking access", new Object[0]);
                        String e3 = adb.a(context).e("refreshToken");
                        t6g.b(context);
                        if (z) {
                            if (e3 == null) {
                                lj0 lj0Var = f6g.c;
                                Status status = new Status(4, null, null, null);
                                dvh.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new w4g(status);
                                basePendingResult.a(status);
                            } else {
                                f6g f6gVar = new f6g(e3);
                                new Thread(f6gVar).start();
                                basePendingResult = f6gVar.b;
                            }
                        } else {
                            r6g r6gVar = new r6g(h4gVar, (byte) 1);
                            h4gVar.b.d(1, r6gVar);
                            basePendingResult = r6gVar;
                        }
                        peg.a(basePendingResult, new Object());
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public a6g(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

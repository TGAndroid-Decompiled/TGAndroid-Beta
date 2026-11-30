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
public final class vcd extends j8d {
    public final byte b = 1;
    public final Object c;

    public vcd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (p6f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(se4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                ddd.b(parcel);
                n4f.a((Status) ddd.a(parcel, Status.CREATOR), (jh0) ddd.a(parcel, jh0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    pdd.x1(revocationBoundService).B1();
                } else {
                    T();
                    x8b a = x8b.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(x8b.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    sb4 a2 = nse.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        dbd dbdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        odd.a.a("Revoking access", new Object[0]);
                        String e3 = x8b.a(context).e("refreshToken");
                        odd.b(context);
                        if (z) {
                            if (e3 == null) {
                                mh0 mh0Var = add.c;
                                Status status = new Status(4, null, null, null);
                                r0f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new sbd(status);
                                basePendingResult.a(status);
                            } else {
                                add addVar = new add(e3);
                                new Thread(addVar).start();
                                basePendingResult = addVar.b;
                            }
                        } else {
                            mdd mddVar = new mdd(dbdVar, (byte) 1);
                            dbdVar.b.d(1, mddVar);
                            basePendingResult = mddVar;
                        }
                        ild.a(basePendingResult, new jnf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public vcd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

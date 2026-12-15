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
public final class gjd extends ted {
    public final byte b = 1;
    public final Object c;

    public gjd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (kdf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(io4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                ojd.b(parcel);
                dbf.a((Status) ojd.a(parcel, Status.CREATOR), (si0) ojd.a(parcel, si0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    akd.P2(revocationBoundService).Q2();
                } else {
                    T();
                    yeb a = yeb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(yeb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    pe4 a2 = hze.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        nhd nhdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zjd.a.a("Revoking access", new Object[0]);
                        String e3 = yeb.a(context).e("refreshToken");
                        zjd.b(context);
                        if (z) {
                            if (e3 == null) {
                                vi0 vi0Var = ljd.c;
                                Status status = new Status(4, null, null, null);
                                j7f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new cid(status);
                                basePendingResult.a(status);
                            } else {
                                ljd ljdVar = new ljd(e3);
                                new Thread(ljdVar).start();
                                basePendingResult = ljdVar.b;
                            }
                        } else {
                            xjd xjdVar = new xjd(nhdVar, (byte) 1);
                            nhdVar.b.d(1, xjdVar);
                            basePendingResult = xjdVar;
                        }
                        urd.a(basePendingResult, new utf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public gjd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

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
public final class cbd extends r6d {
    public final byte b = 1;
    public final Object c;

    public cbd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (u4f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(me4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                kbd.b(parcel);
                u2f.a((Status) kbd.a(parcel, Status.CREATOR), (jh0) kbd.a(parcel, jh0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    wbd.s1(revocationBoundService).x1();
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
                    mb4 a2 = pqe.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        l9d l9dVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vbd.a.a("Revoking access", new Object[0]);
                        String e3 = q7b.a(context).e("refreshToken");
                        vbd.b(context);
                        if (z) {
                            if (e3 == null) {
                                mh0 mh0Var = hbd.c;
                                Status status = new Status(4, null, null, null);
                                vye.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new aad(status);
                                basePendingResult.a(status);
                            } else {
                                hbd hbdVar = new hbd(e3);
                                new Thread(hbdVar).start();
                                basePendingResult = hbdVar.b;
                            }
                        } else {
                            tbd tbdVar = new tbd(l9dVar, (byte) 1);
                            l9dVar.b.d(1, tbdVar);
                            basePendingResult = tbdVar;
                        }
                        mjd.a(basePendingResult, new rlf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public cbd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

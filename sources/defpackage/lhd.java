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
public final class lhd extends zcd {
    public final byte b = 1;
    public final Object c;

    public lhd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (nbf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(bh4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                thd.b(parcel);
                i9f.a((Status) thd.a(parcel, Status.CREATOR), (ri0) thd.a(parcel, ri0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    fid.H(revocationBoundService).I();
                } else {
                    T();
                    ndb a = ndb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(ndb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    ae4 a2 = lxe.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        tfd tfdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        eid.a.a("Revoking access", new Object[0]);
                        String e3 = ndb.a(context).e("refreshToken");
                        eid.b(context);
                        if (z) {
                            if (e3 == null) {
                                ui0 ui0Var = qhd.c;
                                Status status = new Status(4, null, null, null);
                                o5f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new igd(status);
                                basePendingResult.a(status);
                            } else {
                                qhd qhdVar = new qhd(e3);
                                new Thread(qhdVar).start();
                                basePendingResult = qhdVar.b;
                            }
                        } else {
                            cid cidVar = new cid(tfdVar, (byte) 1);
                            tfdVar.b.d(1, cidVar);
                            basePendingResult = cidVar;
                        }
                        zpd.a(basePendingResult, new zrf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public lhd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

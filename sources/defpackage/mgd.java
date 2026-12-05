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
public final class mgd extends acd {
    public final byte b = 1;
    public final Object c;

    public mgd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (naf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(tg4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                ugd.b(parcel);
                i8f.a((Status) ugd.a(parcel, Status.CREATOR), (hi0) ugd.a(parcel, hi0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    ghd.c1(revocationBoundService).d1();
                } else {
                    T();
                    hcb a = hcb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(hcb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    sd4 a2 = hwe.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        ued uedVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fhd.a.a("Revoking access", new Object[0]);
                        String e3 = hcb.a(context).e("refreshToken");
                        fhd.b(context);
                        if (z) {
                            if (e3 == null) {
                                ki0 ki0Var = rgd.c;
                                Status status = new Status(4, null, null, null);
                                n4f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new jfd(status);
                                basePendingResult.a(status);
                            } else {
                                rgd rgdVar = new rgd(e3);
                                new Thread(rgdVar).start();
                                basePendingResult = rgdVar.b;
                            }
                        } else {
                            dhd dhdVar = new dhd(uedVar, (byte) 1);
                            uedVar.b.d(1, dhdVar);
                            basePendingResult = dhdVar;
                        }
                        bpd.a(basePendingResult, new arf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public mgd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}

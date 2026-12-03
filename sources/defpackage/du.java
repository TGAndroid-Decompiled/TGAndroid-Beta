package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class du implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public du(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = setcallrating;
        this.f = arrayList;
        this.g = activity;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                pl.e3(new eu((o) obj5, this.b, (iu) obj4, tLObject, (String) obj3, (cu) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                cg5 cg5Var = (cg5) obj;
                pl.e3(new eu(tLObject, (qd) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (stb) obj2, cg5Var));
                return;
            case 2:
                String str = LaunchActivity.C1;
                pl.e3(new eu((LaunchActivity) obj5, tLObject, this.b, (sl3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                pl.e3(new yk0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (ar8) obj3, (dj0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                return;
            case 4:
                Context context = (Context) obj5;
                stb stbVar = (stb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                zo9 zo9Var = (zo9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        pl.e3(new yc7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, stbVar, bArr, eVar, zo9Var, (byte) 26));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        pl.f3(new pg9(eVar, context, stbVar, zo9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        pl.f3(new q49(eVar, i, zo9Var, (byte) 2), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    pl.f3(new pg9(eVar, context, stbVar, zo9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                pl.e3(new eu((dda) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (pca) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ah7.s1(i).Z3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    dda.S(k5.a(ygc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, qf6.M0(2131752575, null), 1).show();
                    return;
                }
                return;
        }
    }

    public du(qd qdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, stb stbVar, cg5 cg5Var) {
        this.c = qdVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = stbVar;
        this.g = cg5Var;
    }

    public du(dda ddaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, pca pcaVar, int i, String str) {
        this.c = ddaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = pcaVar;
        this.b = i;
        this.e = str;
    }

    public du(Context context, stb stbVar, byte[] bArr, e eVar, zo9 zo9Var, int i) {
        this.c = context;
        this.d = stbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = zo9Var;
        this.b = i;
    }

    public du(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, ar8 ar8Var, dj0 dj0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = ar8Var;
        this.f = dj0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public du(o oVar, int i, iu iuVar, String str, cu cuVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = iuVar;
        this.e = str;
        this.f = cuVar;
        this.g = tL_messages_getWebPage;
    }

    public du(LaunchActivity launchActivity, int i, sl3 sl3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = sl3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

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
public final class ou implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ou(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                bm.f3(new pu((o) obj5, this.b, (su) obj4, tLObject, (String) obj3, (nu) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                ti5 ti5Var = (ti5) obj;
                bm.f3(new pu(tLObject, (de) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (cyb) obj2, ti5Var));
                return;
            case 2:
                String str = LaunchActivity.D1;
                bm.f3(new pu((LaunchActivity) obj5, tLObject, this.b, (om3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                bm.f3(new kl0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (ru8) obj3, (oj0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                return;
            case 4:
                Context context = (Context) obj5;
                cyb cybVar = (cyb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                wy9 wy9Var = (wy9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        bm.f3(new cg7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, cybVar, bArr, eVar, wy9Var, (byte) 27));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        bm.g3(new ik9(eVar, context, cybVar, wy9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        bm.g3(new ly8(eVar, i, wy9Var, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.g3(new ik9(eVar, context, cybVar, wy9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                bm.f3(new pu((tga) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (fga) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    oj7.s1(i).Z3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    tga.S(k5.a(ilc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, ki6.M0(2131752577, null), 1).show();
                    return;
                }
                return;
        }
    }

    public ou(de deVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, cyb cybVar, ti5 ti5Var) {
        this.c = deVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = cybVar;
        this.g = ti5Var;
    }

    public ou(tga tgaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, fga fgaVar, int i, String str) {
        this.c = tgaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = fgaVar;
        this.b = i;
        this.e = str;
    }

    public ou(Context context, cyb cybVar, byte[] bArr, e eVar, wy9 wy9Var, int i) {
        this.c = context;
        this.d = cybVar;
        this.e = bArr;
        this.f = eVar;
        this.g = wy9Var;
        this.b = i;
    }

    public ou(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, ru8 ru8Var, oj0 oj0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = ru8Var;
        this.f = oj0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public ou(o oVar, int i, su suVar, String str, nu nuVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = suVar;
        this.e = str;
        this.f = nuVar;
        this.g = tL_messages_getWebPage;
    }

    public ou(LaunchActivity launchActivity, int i, om3 om3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = om3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

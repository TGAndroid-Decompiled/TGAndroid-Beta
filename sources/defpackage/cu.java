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
public final class cu implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public cu(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                ol.d3(new du((o) obj5, this.b, (hu) obj4, tLObject, (String) obj3, (bu) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                ag5 ag5Var = (ag5) obj;
                ol.d3(new du(tLObject, (pd) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (rtb) obj2, ag5Var));
                return;
            case 2:
                String str = LaunchActivity.C1;
                ol.d3(new du((LaunchActivity) obj5, tLObject, this.b, (rl3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                ol.d3(new xk0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (zq8) obj3, (cj0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                return;
            case 4:
                Context context = (Context) obj5;
                rtb rtbVar = (rtb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                zo9 zo9Var = (zo9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        ol.d3(new bd7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, rtbVar, bArr, eVar, zo9Var, (byte) 26));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        ol.e3(new og9(eVar, context, rtbVar, zo9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        ol.e3(new p49(eVar, i, zo9Var, (byte) 2), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    ol.e3(new og9(eVar, context, rtbVar, zo9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                ol.d3(new du((cda) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (oca) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    yg7.s1(i).X3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    cda.S(k5.a(xgc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, of6.M0(2131752575, null), 1).show();
                    return;
                }
                return;
        }
    }

    public cu(pd pdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, rtb rtbVar, ag5 ag5Var) {
        this.c = pdVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = rtbVar;
        this.g = ag5Var;
    }

    public cu(cda cdaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, oca ocaVar, int i, String str) {
        this.c = cdaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = ocaVar;
        this.b = i;
        this.e = str;
    }

    public cu(Context context, rtb rtbVar, byte[] bArr, e eVar, zo9 zo9Var, int i) {
        this.c = context;
        this.d = rtbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = zo9Var;
        this.b = i;
    }

    public cu(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, zq8 zq8Var, cj0 cj0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = zq8Var;
        this.f = cj0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public cu(o oVar, int i, hu huVar, String str, bu buVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = huVar;
        this.e = str;
        this.f = buVar;
        this.g = tL_messages_getWebPage;
    }

    public cu(LaunchActivity launchActivity, int i, rl3 rl3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = rl3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

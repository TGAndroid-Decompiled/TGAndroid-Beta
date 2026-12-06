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
public final class iu implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public iu(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                ul.e3(new ju((o) obj5, this.b, (nu) obj4, tLObject, (String) obj3, (hu) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                pg5 pg5Var = (pg5) obj;
                ul.e3(new ju(tLObject, (wd) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (nvb) obj2, pg5Var));
                return;
            case 2:
                String str = LaunchActivity.C1;
                ul.e3(new ju((LaunchActivity) obj5, tLObject, this.b, (xl3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                ul.e3(new el0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (qs8) obj3, (ij0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                return;
            case 4:
                Context context = (Context) obj5;
                nvb nvbVar = (nvb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                si9 si9Var = (si9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        ul.e3(new ge7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, nvbVar, bArr, eVar, si9Var, (byte) 27));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        ul.f3(new fi9(eVar, context, nvbVar, si9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        ul.f3(new j69(eVar, i, si9Var, (byte) 2), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    ul.f3(new fi9(eVar, context, nvbVar, si9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                ul.e3(new ju((vea) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (hea) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    qh7.s1(i).Z3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    vea.S(k5.a(uic.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, fg6.M0(2131752576, null), 1).show();
                    return;
                }
                return;
        }
    }

    public iu(wd wdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, nvb nvbVar, pg5 pg5Var) {
        this.c = wdVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = nvbVar;
        this.g = pg5Var;
    }

    public iu(vea veaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, hea heaVar, int i, String str) {
        this.c = veaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = heaVar;
        this.b = i;
        this.e = str;
    }

    public iu(Context context, nvb nvbVar, byte[] bArr, e eVar, si9 si9Var, int i) {
        this.c = context;
        this.d = nvbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = si9Var;
        this.b = i;
    }

    public iu(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, qs8 qs8Var, ij0 ij0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = qs8Var;
        this.f = ij0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public iu(o oVar, int i, nu nuVar, String str, hu huVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = nuVar;
        this.e = str;
        this.f = huVar;
        this.g = tL_messages_getWebPage;
    }

    public iu(LaunchActivity launchActivity, int i, xl3 xl3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = xl3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

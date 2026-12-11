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
public final class nu implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public nu(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                am.f3(new ou((o) obj5, this.b, (ru) obj4, tLObject, (String) obj3, (mu) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                am.f3(new ou(tLObject, (ce) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (ewb) obj2, (th5) obj));
                return;
            case 2:
                String str = LaunchActivity.D1;
                am.f3(new ou((LaunchActivity) obj5, tLObject, this.b, (am3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                am.f3(new kl0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (lt8) obj3, (oj0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                return;
            case 4:
                Context context = (Context) obj5;
                ewb ewbVar = (ewb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                nx9 nx9Var = (nx9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        am.f3(new ze7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, ewbVar, bArr, eVar, nx9Var, (byte) 27));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        am.g3(new aj9(eVar, context, ewbVar, nx9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        am.g3(new hz8(eVar, i, nx9Var, (byte) 4), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    am.g3(new aj9(eVar, context, ewbVar, nx9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                am.f3(new ou((ifa) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (uea) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    li7.s1(i).Z3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    ifa.S(k5.a(djc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, jh6.M0(2131752577, null), 1).show();
                    return;
                }
                return;
        }
    }

    public nu(ce ceVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, ewb ewbVar, th5 th5Var) {
        this.c = ceVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = ewbVar;
        this.g = th5Var;
    }

    public nu(ifa ifaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, uea ueaVar, int i, String str) {
        this.c = ifaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = ueaVar;
        this.b = i;
        this.e = str;
    }

    public nu(Context context, ewb ewbVar, byte[] bArr, e eVar, nx9 nx9Var, int i) {
        this.c = context;
        this.d = ewbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = nx9Var;
        this.b = i;
    }

    public nu(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, lt8 lt8Var, oj0 oj0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = lt8Var;
        this.f = oj0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public nu(o oVar, int i, ru ruVar, String str, mu muVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = ruVar;
        this.e = str;
        this.f = muVar;
        this.g = tL_messages_getWebPage;
    }

    public nu(LaunchActivity launchActivity, int i, am3 am3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = am3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

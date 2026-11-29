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
public final class qu implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public qu(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                hm.c3(new ru((o) obj5, this.b, (vu) obj4, tLObject, (String) obj3, (pu) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                hm.c3(new ru(tLObject, (ie) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (wqb) obj2, (ae5) obj));
                return;
            case 2:
                String str = LaunchActivity.C1;
                hm.c3(new ru((LaunchActivity) obj5, tLObject, this.b, (bl3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                hm.c3(new d94(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (go8) obj3, (nnd) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj));
                return;
            case 4:
                Context context = (Context) obj5;
                wqb wqbVar = (wqb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                op9 op9Var = (op9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        hm.c3(new cb7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, wqbVar, bArr, eVar, op9Var, (byte) 22));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        hm.d3(new yd9(eVar, context, wqbVar, op9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        hm.d3(new p59(eVar, i, op9Var, (byte) 1), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    hm.d3(new yd9(eVar, context, wqbVar, op9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                hm.c3(new ru((jaa) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (v9a) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ye7.t1(i).Z3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    jaa.S(k5.a(aec.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, nd6.M0(2131752551, null), 1).show();
                    return;
                }
                return;
        }
    }

    public qu(ie ieVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, wqb wqbVar, ae5 ae5Var) {
        this.c = ieVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = wqbVar;
        this.g = ae5Var;
    }

    public qu(jaa jaaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, v9a v9aVar, int i, String str) {
        this.c = jaaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = v9aVar;
        this.b = i;
        this.e = str;
    }

    public qu(Context context, wqb wqbVar, byte[] bArr, e eVar, op9 op9Var, int i) {
        this.c = context;
        this.d = wqbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = op9Var;
        this.b = i;
    }

    public qu(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, go8 go8Var, nnd nndVar, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = go8Var;
        this.f = nndVar;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public qu(o oVar, int i, vu vuVar, String str, pu puVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = vuVar;
        this.e = str;
        this.f = puVar;
        this.g = tL_messages_getWebPage;
    }

    public qu(LaunchActivity launchActivity, int i, bl3 bl3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = bl3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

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
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_phone_setCallRating;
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

    public ou(int i, boolean[] zArr, File file, TLMethod_phone_setCallRating tLMethod_phone_setCallRating, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = tLMethod_phone_setCallRating;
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
                bm.g3(new pu((o) obj5, this.b, (su) obj4, tLObject, (String) obj3, (nu) obj2, (TLMethod_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                bm.g3(new pu(tLObject, (de) obj5, (Context) obj4, this.b, (TLMethod_phone_exportGroupCallInvite) obj3, (k0c) obj2, (ej5) obj));
                return;
            case 2:
                String str = LaunchActivity.G1;
                bm.g3(new pu((LaunchActivity) obj5, tLObject, this.b, (om3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                bm.g3(new jl0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (jw8) obj3, (syd) obj2, this.b, tL_error, (TLMethod_payments_canPurchaseStore) obj, (byte) 5));
                return;
            case 4:
                Context context = (Context) obj5;
                k0c k0cVar = (k0c) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                ay9 ay9Var = (ay9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        bm.g3(new gg7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, k0cVar, bArr, eVar, ay9Var, (byte) 28));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        bm.h3(new dm9(eVar, context, k0cVar, ay9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        bm.h3(new b29(eVar, i, ay9Var, (byte) 4), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.h3(new dm9(eVar, context, k0cVar, ay9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                bm.g3(new pu((pia) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (bia) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TLMethod_phone_setCallRating tLMethod_phone_setCallRating = (TLMethod_phone_setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    pk7.u1(i).b4((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && tLMethod_phone_setCallRating.rating < 4) {
                    pia.S(k5.a(znc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, wi6.M0(2131752577, null), 1).show();
                    return;
                }
                return;
        }
    }

    public ou(de deVar, Context context, int i, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, k0c k0cVar, ej5 ej5Var) {
        this.c = deVar;
        this.d = context;
        this.b = i;
        this.e = tLMethod_phone_exportGroupCallInvite;
        this.f = k0cVar;
        this.g = ej5Var;
    }

    public ou(pia piaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, bia biaVar, int i, String str) {
        this.c = piaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = biaVar;
        this.b = i;
        this.e = str;
    }

    public ou(Context context, k0c k0cVar, byte[] bArr, e eVar, ay9 ay9Var, int i) {
        this.c = context;
        this.d = k0cVar;
        this.e = bArr;
        this.f = eVar;
        this.g = ay9Var;
        this.b = i;
    }

    public ou(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, jw8 jw8Var, syd sydVar, int i, TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = jw8Var;
        this.f = sydVar;
        this.b = i;
        this.g = tLMethod_payments_canPurchaseStore;
    }

    public ou(o oVar, int i, su suVar, String str, nu nuVar, TLMethod_messages_getWebPage tLMethod_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = suVar;
        this.e = str;
        this.f = nuVar;
        this.g = tLMethod_messages_getWebPage;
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

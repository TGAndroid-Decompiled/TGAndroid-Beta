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
public final class pt implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public pt(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                gl.d3(new qt((o) obj5, this.b, (ut) obj4, tLObject, (String) obj3, (ot) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                gl.d3(new qt(tLObject, (hd) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (ysb) obj2, (hf5) obj));
                return;
            case 2:
                String str = LaunchActivity.C1;
                gl.d3(new qt((LaunchActivity) obj5, tLObject, this.b, (yk3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                gl.d3(new h94(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (kq8) obj3, (pi0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj));
                return;
            case 4:
                Context context = (Context) obj5;
                ysb ysbVar = (ysb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                iq9 iq9Var = (iq9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        gl.d3(new jc7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, ysbVar, bArr, eVar, iq9Var, (byte) 26));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        gl.e3(new yf9(eVar, context, ysbVar, iq9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        gl.e3(new q79(eVar, i, iq9Var, (byte) 1), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    gl.e3(new yf9(eVar, context, ysbVar, iq9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                gl.d3(new qt((nca) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (yba) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    fg7.s1(i).Y3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    nca.S(k5.a(bgc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, ve6.M0(2131752575, null), 1).show();
                    return;
                }
                return;
        }
    }

    public pt(hd hdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, ysb ysbVar, hf5 hf5Var) {
        this.c = hdVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = ysbVar;
        this.g = hf5Var;
    }

    public pt(nca ncaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, yba ybaVar, int i, String str) {
        this.c = ncaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = ybaVar;
        this.b = i;
        this.e = str;
    }

    public pt(Context context, ysb ysbVar, byte[] bArr, e eVar, iq9 iq9Var, int i) {
        this.c = context;
        this.d = ysbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = iq9Var;
        this.b = i;
    }

    public pt(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, kq8 kq8Var, pi0 pi0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = kq8Var;
        this.f = pi0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public pt(o oVar, int i, ut utVar, String str, ot otVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = utVar;
        this.e = str;
        this.f = otVar;
        this.g = tL_messages_getWebPage;
    }

    public pt(LaunchActivity launchActivity, int i, yk3 yk3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = yk3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

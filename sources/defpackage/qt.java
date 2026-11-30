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
public final class qt implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public qt(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                gl.d3(new rt((o) obj5, this.b, (vt) obj4, tLObject, (String) obj3, (pt) obj2, (TLRPC.TL_messages_getWebPage) obj, (byte) 0));
                return;
            case 1:
                gl.d3(new rt(tLObject, (hd) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (kqb) obj2, (ed5) obj));
                return;
            case 2:
                String str = LaunchActivity.C1;
                gl.d3(new rt((LaunchActivity) obj5, tLObject, this.b, (dk3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                gl.d3(new j84(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (yn8) obj3, (bnd) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj));
                return;
            case 4:
                Context context = (Context) obj5;
                kqb kqbVar = (kqb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                ep9 ep9Var = (ep9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        gl.d3(new ga7((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, kqbVar, bArr, eVar, ep9Var, (byte) 24));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        gl.e3(new nd9(eVar, context, kqbVar, ep9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        gl.e3(new i59(eVar, i, ep9Var, (byte) 1), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    gl.e3(new nd9(eVar, context, kqbVar, ep9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                gl.d3(new rt((eaa) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (p9a) obj, this.b, (String) obj3, (byte) 18));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ce7.s1(i).Y3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    eaa.S(k5.a(pdc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, sc6.M0(2131752575, null), 1).show();
                    return;
                }
                return;
        }
    }

    public qt(hd hdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, kqb kqbVar, ed5 ed5Var) {
        this.c = hdVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = kqbVar;
        this.g = ed5Var;
    }

    public qt(eaa eaaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, p9a p9aVar, int i, String str) {
        this.c = eaaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = p9aVar;
        this.b = i;
        this.e = str;
    }

    public qt(Context context, kqb kqbVar, byte[] bArr, e eVar, ep9 ep9Var, int i) {
        this.c = context;
        this.d = kqbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = ep9Var;
        this.b = i;
    }

    public qt(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, yn8 yn8Var, bnd bndVar, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = yn8Var;
        this.f = bndVar;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public qt(o oVar, int i, vt vtVar, String str, pt ptVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = vtVar;
        this.e = str;
        this.f = ptVar;
        this.g = tL_messages_getWebPage;
    }

    public qt(LaunchActivity launchActivity, int i, dk3 dk3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = dk3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

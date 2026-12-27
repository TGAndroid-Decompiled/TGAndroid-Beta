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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class ov implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ov(int i, boolean[] zArr, File file, xgd xgdVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = xgdVar;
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
                an.h3(new pv((o) obj5, this.b, (sv) obj4, tLObject, (String) obj3, (nv) obj2, (s8d) obj, (byte) 0));
                return;
            case 1:
                an.h3(new pv(tLObject, (df) obj5, (Context) obj4, this.b, (zfd) obj3, (krd) obj2, (ko5) obj));
                return;
            case 2:
                String str = LaunchActivity.I1;
                an.h3(new pv((LaunchActivity) obj5, tLObject, this.b, (zp3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                return;
            case 3:
                an.h3(new wm0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (t29) obj3, (lrf) obj2, this.b, tL_error, (tcd) obj, (byte) 5));
                return;
            case 4:
                Context context = (Context) obj5;
                krd krdVar = (krd) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                wy9 wy9Var = (wy9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof tic) {
                        an.h3(new ul7((tic) tLObject, context, krdVar, bArr, eVar, wy9Var, (byte) 29));
                        return;
                    } else if (tLObject instanceof uic) {
                        an.i3(new rs9(eVar, context, krdVar, wy9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof sic) {
                        an.i3(new p89(eVar, i, wy9Var, (byte) 4), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    an.i3(new rs9(eVar, context, krdVar, wy9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                an.h3(new pv((wpa) obj5, tLObject, (TLRPC.InputFile) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (ipa) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                xgd xgdVar = (xgd) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    kq7.w1(i).f4((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && xgdVar.rating < 4) {
                    wpa.S(k5.a(mfe.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, qo6.M0(2131752545, null), 1).show();
                    return;
                }
                return;
        }
    }

    public ov(df dfVar, Context context, int i, zfd zfdVar, krd krdVar, ko5 ko5Var) {
        this.c = dfVar;
        this.d = context;
        this.b = i;
        this.e = zfdVar;
        this.f = krdVar;
        this.g = ko5Var;
    }

    public ov(wpa wpaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, ipa ipaVar, int i, String str) {
        this.c = wpaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = ipaVar;
        this.b = i;
        this.e = str;
    }

    public ov(Context context, krd krdVar, byte[] bArr, e eVar, wy9 wy9Var, int i) {
        this.c = context;
        this.d = krdVar;
        this.e = bArr;
        this.f = eVar;
        this.g = wy9Var;
        this.b = i;
    }

    public ov(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, t29 t29Var, lrf lrfVar, int i, tcd tcdVar) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = t29Var;
        this.f = lrfVar;
        this.b = i;
        this.g = tcdVar;
    }

    public ov(o oVar, int i, sv svVar, String str, nv nvVar, s8d s8dVar) {
        this.c = oVar;
        this.b = i;
        this.d = svVar;
        this.e = str;
        this.f = nvVar;
        this.g = s8dVar;
    }

    public ov(LaunchActivity launchActivity, int i, zp3 zp3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = zp3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}

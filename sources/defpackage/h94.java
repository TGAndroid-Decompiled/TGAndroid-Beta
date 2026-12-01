package defpackage;

import android.widget.TextView;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Wallet.c;
public final class h94 implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public h94(int i, File file, String str, hd hdVar, boolean[] zArr, String str2, shc shcVar, boolean[] zArr2) {
        this.d = i;
        this.e = file;
        this.b = str;
        this.f = hdVar;
        this.h = zArr;
        this.c = str2;
        this.n = shcVar;
        this.r = zArr2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.run():void");
    }

    public h94(s55 s55Var, String str, byte[] bArr, JSONObject jSONObject, String str2, int i, l85 l85Var, c cVar) {
        this.e = s55Var;
        this.b = str;
        this.f = bArr;
        this.h = jSONObject;
        this.c = str2;
        this.d = i;
        this.n = l85Var;
        this.r = cVar;
    }

    public h94(TLObject tLObject, e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, kq8 kq8Var, pi0 pi0Var, int i, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.h = tLObject;
        this.e = eVar;
        this.f = tL_inputStorePaymentPremiumSubscription;
        this.n = kq8Var;
        this.r = pi0Var;
        this.d = i;
        this.b = tL_error;
        this.c = tL_payments_canPurchaseStore;
    }

    public h94(ExternalActionActivity externalActionActivity, hd hdVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.e = externalActionActivity;
        this.f = hdVar;
        this.h = tLObject;
        this.d = i;
        this.n = authorizationform;
        this.r = getauthorizationform;
        this.b = str;
        this.c = str2;
    }

    public h94(Runnable[] runnableArr, TextView[] textViewArr, int i, ysb ysbVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.e = runnableArr;
        this.f = textViewArr;
        this.d = i;
        this.h = ysbVar;
        this.n = wallettransaction;
        this.r = strArr;
        this.b = zArr;
        this.c = bArr;
    }
}

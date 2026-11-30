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
public final class j84 implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public j84(int i, File file, String str, hd hdVar, boolean[] zArr, String str2, gfc gfcVar, boolean[] zArr2) {
        this.d = i;
        this.e = file;
        this.b = str;
        this.f = hdVar;
        this.h = zArr;
        this.c = str2;
        this.n = gfcVar;
        this.r = zArr2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.run():void");
    }

    public j84(z35 z35Var, String str, byte[] bArr, JSONObject jSONObject, String str2, int i, k65 k65Var, c cVar) {
        this.e = z35Var;
        this.b = str;
        this.f = bArr;
        this.h = jSONObject;
        this.c = str2;
        this.d = i;
        this.n = k65Var;
        this.r = cVar;
    }

    public j84(TLObject tLObject, e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, yn8 yn8Var, bnd bndVar, int i, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.h = tLObject;
        this.e = eVar;
        this.f = tL_inputStorePaymentPremiumSubscription;
        this.n = yn8Var;
        this.r = bndVar;
        this.d = i;
        this.b = tL_error;
        this.c = tL_payments_canPurchaseStore;
    }

    public j84(ExternalActionActivity externalActionActivity, hd hdVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.e = externalActionActivity;
        this.f = hdVar;
        this.h = tLObject;
        this.d = i;
        this.n = authorizationform;
        this.r = getauthorizationform;
        this.b = str;
        this.c = str2;
    }

    public j84(Runnable[] runnableArr, TextView[] textViewArr, int i, kqb kqbVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.e = runnableArr;
        this.f = textViewArr;
        this.d = i;
        this.h = kqbVar;
        this.n = wallettransaction;
        this.r = strArr;
        this.b = zArr;
        this.c = bArr;
    }
}

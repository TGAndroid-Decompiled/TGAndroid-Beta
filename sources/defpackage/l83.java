package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;
public final class l83 implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public l83(v61 v61Var, qqc qqcVar, int i, dz0[] dz0VarArr, wie wieVar, boolean[] zArr, Activity activity) {
        this.c = v61Var;
        this.d = qqcVar;
        this.b = i;
        this.e = dz0VarArr;
        this.f = wieVar;
        this.h = zArr;
        this.n = activity;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        JSONObject jSONObject = null;
        int i = this.b;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ((DataAutoDownloadActivity) obj6).w0((ufe) obj5, (ufe[]) obj4, this.b, (rs6[]) obj3, (xfe[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                h2e h2eVar = (h2e) obj5;
                boolean[] zArr = (boolean[]) obj4;
                dz0 dz0Var = (dz0) obj3;
                v61 v61Var = (v61) obj2;
                hx0 hx0Var = (hx0) obj;
                if (!((v61) obj6).U) {
                    if (h2eVar != null && !TextUtils.isEmpty(h2eVar.url)) {
                        if (!v61Var.U) {
                            v61Var.setLoading(true);
                            if (hx0Var != null) {
                                boolean z = hx0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                hx0Var.v("oauth_result_failed", jSONObject);
                            }
                            ?? tLMethod = new TLMethod();
                            tLMethod.url = h2eVar.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new yf7(zArr, dz0Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    dz0Var.dismiss();
                    return;
                }
                return;
            case 2:
                v61 v61Var2 = (v61) obj6;
                qqc qqcVar = (qqc) obj5;
                dz0[] dz0VarArr = (dz0[]) obj4;
                wie wieVar = (wie) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!v61Var2.U) {
                    v61Var2.setLoading(true);
                    if (qqcVar.chat_invite_hash != null) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.hash = qqcVar.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new vv0(v61Var2, dz0VarArr, wieVar, i2, (qvd) tLMethod2));
                        return;
                    } else if (qqcVar.invoice_slug != null) {
                        zArr2[0] = true;
                        e21.t(activity, Uri.parse("https://t.me/$" + qqcVar.invoice_slug), true, false, false, new u6b(v61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                fs7[] fs7VarArr = (fs7[]) obj5;
                wie wieVar2 = (wie) obj4;
                vxa vxaVar = (vxa) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    ew0 ew0Var = new ew0(zArr3, fs7VarArr, wieVar2, vxaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        ew0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c F = c.F(i);
                    String str2 = wallettransaction.comment;
                    c.V("decrypting transaction comment");
                    F.H(true, false, false, new p(F, ew0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public l83(v61 v61Var, h2e h2eVar, boolean[] zArr, dz0 dz0Var, v61 v61Var2, hx0 hx0Var, int i) {
        this.c = v61Var;
        this.d = h2eVar;
        this.e = zArr;
        this.f = dz0Var;
        this.h = v61Var2;
        this.n = hx0Var;
        this.b = i;
    }

    public l83(DataAutoDownloadActivity dataAutoDownloadActivity, ufe ufeVar, ufe[] ufeVarArr, int i, rs6[] rs6VarArr, xfe[] xfeVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = ufeVar;
        this.e = ufeVarArr;
        this.b = i;
        this.f = rs6VarArr;
        this.h = xfeVarArr;
        this.n = animatorSetArr;
    }

    public l83(boolean[] zArr, fs7[] fs7VarArr, wie wieVar, vxa vxaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = fs7VarArr;
        this.e = wieVar;
        this.f = vxaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
